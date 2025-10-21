package com.enigmacamp.lc.client;


import com.enigmacamp.lc.client.dto.GeminiDto;
import com.enigmacamp.lc.config.GeminiFeignConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "Gemini",
        url = "${gemini.api.url}",
        configuration = GeminiFeignConfig.class
)
public interface GeminiFeignClient {

    // Endpoint untuk model gemini-2.5-flash
    @PostMapping("/v1/models/gemini-2.5-flash:generateContent")
    GeminiDto.ApiResponse generateContent(@RequestBody GeminiDto.ApiRequest request);
}
