package com.enigmacamp.lc.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

@Slf4j
public class JsonUtil {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    //convert JSON string ke java obj

    public static <T> T fromJson(String json, TypeReference<T> typeRef){
        try{
            return objectMapper.readValue(json, typeRef);
        }catch (IOException e){
            log.error("Error reading json {}", e.getMessage());
            throw new RuntimeException("Error read JSON to convert", e);
        }
    }
}
