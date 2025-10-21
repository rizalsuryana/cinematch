package com.enigmacamp.lc.model.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL) //biar field yang null gak di ajak

public class AuthResponse {
    private String accessToken;
    private String refreshToken;
    private String tokenType;
    private Long tokenExpiration;
    private String username;
    private String role;

}

