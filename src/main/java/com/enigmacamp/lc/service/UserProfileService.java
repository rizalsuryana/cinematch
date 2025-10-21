package com.enigmacamp.lc.service;

import com.enigmacamp.lc.exception.ResourceDuplicateException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.enigmacamp.lc.client.dto.GeminiDto;
import com.enigmacamp.lc.entity.UserProfile;
import com.enigmacamp.lc.exception.ResourceNotFoundException;
import com.enigmacamp.lc.model.request.UserProfileRequest;
import com.enigmacamp.lc.repository.UserProfileRepository;
import com.enigmacamp.lc.utils.JsonUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserProfileService {
    private final UserProfileRepository userProfileRepository;

    @Transactional(rollbackFor = Exception.class)
    public UserProfile create(UserProfileRequest request) {

        isUsernameExist(request);
        UserProfile user = UserProfile.builder()
                .username(request.getUsername().toLowerCase())
                .name(request.getName())
                .birthDate(request.getBirthDate())
                .hobbies(request.getHobbies())
                .personality(request.getPersonality())
                .isDeleted(false)
                .build();

        return userProfileRepository.save(user);
    }

    public Page<UserProfile> getAll(Pageable pageable) {
        // yang tidak kena softDelete
        return userProfileRepository.findAllByIsDeletedFalse(pageable);
    }

    public UserProfile getById(Long id) {
        return userProfileRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with id " + id + " is not found"));
    }


    @Transactional(rollbackFor = Exception.class)
    public UserProfile update(Long id, UserProfileRequest request) {

        //cek id
        UserProfile userUpdate = getById(id);
        isUsernameExist(request);


        //mapping
        userUpdate.setUsername(request.getUsername().toLowerCase());
        userUpdate.setName(request.getName());
        userUpdate.setBirthDate(request.getBirthDate());
        userUpdate.setHobbies(request.getHobbies());
        userUpdate.setPersonality(request.getPersonality());

        return userProfileRepository.save(userUpdate);
    }


    @Transactional(rollbackFor = Exception.class)
    public void softDelete(Long id) {
        // cek id
        UserProfile userToDelete = getById(id);

        userToDelete.setIsDeleted(true);
        userProfileRepository.save(userToDelete);

    }


    private void isUsernameExist(UserProfileRequest request) {
        if (request.getId() != null) {
            if (userProfileRepository.existsByUsernameAndIdNot(request.getUsername().toLowerCase(), request.getId())) {
                throw new ResourceDuplicateException("username already exists");
            }
        } else {
            if (userProfileRepository.existsByUsername(request.getUsername().toLowerCase())) {
                throw new ResourceDuplicateException("username already exists");
            }
        }
    }


    //    Konversi Json rekomendasi dari db
    public List<String> extractTitlesFromRecommendation(String jsonRecommendation) {
        if (jsonRecommendation == null || jsonRecommendation.trim().isEmpty() || "[]".equals(jsonRecommendation)) {
            return Collections.emptyList();
        }
        try {

            List<GeminiDto.FilmRecommendation> films =
                    JsonUtil.fromJson(jsonRecommendation, new TypeReference<List<GeminiDto.FilmRecommendation>>() {
                    });

            return films.stream()
                    .map(GeminiDto.FilmRecommendation::getTitle)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            System.err.println("Error parsing recommendation JSON for display: " + e.getMessage());
            return List.of("Recommendation data is corrupt or invalid.");
        }
    }

}

