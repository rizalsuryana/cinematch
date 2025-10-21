package com.enigmacamp.lc.controller;


import com.enigmacamp.lc.entity.UserProfile;
import com.enigmacamp.lc.model.request.UserProfileRequest;
import com.enigmacamp.lc.model.response.ApiResponse;
import com.enigmacamp.lc.model.response.UserProfileResponse;
import com.enigmacamp.lc.service.UserProfileService;
import com.enigmacamp.lc.utils.ResponseUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserProfileController {

    private final UserProfileService userProfileService;


    //Helper
    private UserProfileResponse mapToResponse(UserProfile user){
        List<String> recommendedFilmsTitles = userProfileService
                .extractTitlesFromRecommendation(user.getRecommendedFilms());

        return UserProfileResponse.builder()
                .username(user.getUsername())
                .id(user.getId())
                .name(user.getName())
                .birthDate(user.getBirthDate())
                .personality(user.getPersonality())
                .hobbies(user.getHobbies())
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .recommendedFilms(recommendedFilmsTitles)
                .build();
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserProfileResponse>> createUser(@RequestBody @Valid UserProfileRequest request) {
        UserProfile newUser = userProfileService.create(request);
        return ResponseUtil.buildSingleResponse(
                HttpStatus.CREATED,
                "User profile created successfully",
                mapToResponse(newUser)
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserProfileResponse>>> getAllUsers(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(Math.max(page - 1, 0), size);
        Page<UserProfile> userPage = userProfileService.getAll(pageable);

        Page<UserProfileResponse> responsePage = userPage.map(this::mapToResponse);

        return ResponseUtil.buildPageResponse(
                HttpStatus.OK,
                "User list retrieved successfully",
                responsePage
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserProfileResponse>> getUserById(@PathVariable Long id) {
        UserProfile user = userProfileService.getById(id);
        return ResponseUtil.buildSingleResponse(
                HttpStatus.OK,
                "User profile retrieved successfully",
                mapToResponse(user)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserProfileResponse>> updateUser(@PathVariable Long id, @RequestBody @Valid UserProfileRequest request) {
        UserProfile updatedUser = userProfileService.update(id, request);
        return ResponseUtil.buildSingleResponse(
                HttpStatus.OK,
                "User profile updated successfully",
                mapToResponse(updatedUser)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> softDeleteUser(@PathVariable Long id) {
        userProfileService.softDelete(id);
        return ResponseUtil.buildSingleResponse(
                HttpStatus.OK,
                "User profile deleted successfully (soft delete)",
                null
        );
    }


}
