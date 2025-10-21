package com.enigmacamp.lc.service;

import com.enigmacamp.lc.entity.User;
import com.enigmacamp.lc.entity.UserRole;
import com.enigmacamp.lc.model.request.AuthRequest;
import com.enigmacamp.lc.model.response.AuthResponse;
import com.enigmacamp.lc.repository.UserRepository;
import com.enigmacamp.lc.security.JwtTokenProvider;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final JwtTokenProvider jwtTokenProvider;
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${cinematch.admin.username}")
    private String ADMIN_USERNAME;

    @Value("${cinematch.admin.password}")
    private String ADMIN_PASSWORD;

    public AuthResponse login(AuthRequest request) {
        //TODO :
        //?1. User authentication
        //*a. using authentication manager

        Authentication authentication = authenticationManager.authenticate
                (new UsernamePasswordAuthenticationToken(
                                request.getUsername(),
                                request.getPassword()
                        )
                );

        //ambil principal user sesuai request yang dikirim
        User user = (User) authentication.getPrincipal();

        //?2. Generate token
        //?3. Return authResponse
        String token = jwtTokenProvider.generateToken(user);
        return AuthResponse.builder()
                .accessToken(token)
                .tokenType("Bearer")
                .role(user.getRole().getRoleName())
                .build();
    }

    /*berfungsi untuk menandai sebuah method yang harus dijalankan
    setelah bean selesai diinisialisasi, tapi sebelum bean tersebut digunakan*/
    @PostConstruct
    public void adminSeeder(){
        if(userRepository.existsByUsername(ADMIN_USERNAME))
            return;

        userRepository.save(User.builder()
                .username(ADMIN_USERNAME)
                .password(passwordEncoder.encode(ADMIN_PASSWORD))
                .role(UserRole.ADMIN)
                .enabled(true)
                .build());
    }



}
