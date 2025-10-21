package com.enigmacamp.lc.service;

import com.enigmacamp.lc.client.GeminiFeignClient;
import com.enigmacamp.lc.client.dto.GeminiDto;
import com.enigmacamp.lc.entity.Film;
import com.enigmacamp.lc.entity.UserProfile;
import com.enigmacamp.lc.repository.FilmRepository;
import com.enigmacamp.lc.repository.UserProfileRepository;
import com.enigmacamp.lc.utils.JsonUtil;
import lombok.RequiredArgsConstructor;
import com.fasterxml.jackson.core.type.TypeReference;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GeminiService {
    private final UserProfileService userProfileService;
    private final UserProfileRepository userProfileRepository;
    private final FilmRepository filmRepository;
    private final GeminiFeignClient geminiFeignClient;


    @Transactional(rollbackFor = Exception.class)
    public List<GeminiDto.FilmRecommendation> generateAndSaveRecommendationFilm(Long userId) {
        //*1 Amvil user profile
        UserProfile userProfile = userProfileService.getById(userId);

        //*2 Ambil semua film dari db
        List<Film> availableFilms = filmRepository.findAll();

        // Cek db kosong apa gak
        if (availableFilms.isEmpty()) {
            throw new RuntimeException("List film is empty. Cannot generate suggestion");
        }

        //* 3 Generate
        String prompt = buildRecommendationPrompt(userProfile.getHobbies(), availableFilms);

        //* 4 Build Request
        GeminiDto.ApiRequest request = buildGeminiRequest(prompt);

        //* 5 call api gemini
        GeminiDto.ApiResponse response = geminiFeignClient.generateContent(request);

        //* 6 extrack Json
        String jsonResult = extractJsonFromGeminiResponse(response);

        //* 7 Parse Json ke dto
        List<GeminiDto.FilmRecommendation> recommendedFilms = JsonUtil.fromJson(
                jsonResult, new TypeReference<List<GeminiDto.FilmRecommendation>>() {}
        );

        // Pengecekan jika Gemini tidak merekomendasikan apapun
        if (recommendedFilms.isEmpty()) {
            throw new RuntimeException("No film recommendations could be generated for the user's hobbies based on the available film list.");
        }

        //* 8 Sve hasil json mentah ke db
        userProfile.setRecommendedFilms(jsonResult);
        userProfileRepository.save(userProfile);

        return recommendedFilms;
    }


    //
    private String buildRecommendationPrompt(List<String> hobbies, List<Film> availableFilms) {
        String hobbyList = hobbies.stream().collect(Collectors.joining(", "));

        // jait film /format
        String filmContext = availableFilms.stream()
                .map(f -> String.format("{title: %s, genre: %s, year: %d}",
                        f.getTitle(), f.getGenre(), f.getYear()))
                .collect(Collectors.joining("; "));

        return "Berdasarkan hobi user berikut: " + hobbyList +
                ". " +
                "REKOMENDASIKAN HANYA 3 film yang PALING COCOK DARI DAFTAR FILM LOKAL BERIKUT: [" + filmContext + "]. " +
                "Jawab dalam format JSON array valid dengan field title, genre, dan year (integer)." +
                "JANGAN sertakan teks lain selain JSON array valid.";
    }

    private GeminiDto.ApiRequest buildGeminiRequest(String prompt) {
        return GeminiDto.ApiRequest.builder()
                .contents(List.of(
                        GeminiDto.Content.builder()
                                .parts(List.of(GeminiDto.Part.builder().text(prompt).build())
                                ).build()
                )).build();
    }

    private String extractJsonFromGeminiResponse(GeminiDto.ApiResponse response) {
        if (response != null && response.getCandidates() != null && !response.getCandidates().isEmpty()) {
            String text = response.getCandidates().getFirst().getContent().getParts().getFirst().getText().trim();

            // Hapus markdown ```json jika ada
            if (text.startsWith("```json")) {
                text = text.substring(7, text.lastIndexOf("```")).trim();
            }
            return text;
        }
        throw new RuntimeException("Gagal mendapatkan respons film yang valid dari Gemini API.");
    }
}
