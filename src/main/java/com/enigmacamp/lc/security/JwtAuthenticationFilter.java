package com.enigmacamp.lc.security;


import com.enigmacamp.lc.entity.User;
import com.enigmacamp.lc.exception.JwtAuthenticationException;
import com.enigmacamp.lc.service.UserService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
@Slf4j
@Component
@RequiredArgsConstructor
// OncePerRequestFilter --> digunaka/dijalankan untuk 1x user request
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtTokenProvider jwtTokenProvider;
    private final UserService userService;

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {

        try {
            //TODO :
            //*1 Get auth header --> Bearer <token> + validation
            String header = request.getHeader("Authorization");
            if (header == null || !header.startsWith("Bearer ")) {
                filterChain.doFilter(request, response);
                return;
            }
            //*2 Get token and extract
            String tokenJwt = header.substring(7); // "Bearer " --> 7 (dimulai dari index 7)

            if (jwtTokenProvider.verifyToken(tokenJwt)) {
                //*3 Load user by username + check authentication
                String username = jwtTokenProvider.extractUsername(tokenJwt);
                if (username != null) {
                    User user = (User) userService.loadUserByUsername(username);
                    UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                            user,
                            null,
                            user.getAuthorities()
                    );
                    //get IP address and SessionId from request user
                    authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    //*4 Send to auth context --> isLoggedIn (true/false)
                    SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                }
            }
            //*5 Continue --> user can access --> controller
            filterChain.doFilter(request, response);
        } catch (JwtAuthenticationException e){
            log.error("Jwt authentication failed: {}", e.getMessage());
            request.setAttribute("jwtException", e);
            filterChain.doFilter(request, response);
        } catch (Exception e){
            log.error("Cannot set user authentication: {}", e.getMessage());
            filterChain.doFilter(request, response);
        }

    }
}