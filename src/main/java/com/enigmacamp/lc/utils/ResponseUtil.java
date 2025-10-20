package com.enigmacamp.lc.utils;

import com.enigmacamp.lc.model.response.ApiResponse;
import com.enigmacamp.lc.model.response.ErrorResponse;
import com.enigmacamp.lc.model.response.PagingResponse;
import com.enigmacamp.lc.model.response.StatusResponse;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

public class ResponseUtil {

    //build single response
    public static <T>ResponseEntity<ApiResponse<T>> buildSingleResponse(
            HttpStatus httpStatus,
            String message,
            T data
    ){
        //status response
        StatusResponse status = StatusResponse.builder()
                .code(httpStatus.value())
                .description(message)
                .build();

        //Data
        ApiResponse<T> response = ApiResponse.<T>builder()
                .status(status)
                .data(data)
                .build();

        return ResponseEntity.status(httpStatus).body(response);
    }



    //build page response
    public static <T> ResponseEntity<ApiResponse<List<T>>> buildPageResponse(
            HttpStatus httpStatus,
            String message,
            Page<T> page
    ){
        //Status response
        StatusResponse status = StatusResponse.builder()
                .code(httpStatus.value())
                .description(message)
                .build();

        //paging
        PagingResponse paging = PagingResponse.builder()
                .page(page.getNumber() + 1)
                .rowsPerPage(page.getSize())
                .totalRows(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .hasNext(page.hasNext())
                .hasPrevious(page.hasPrevious())
                .build();

        // Data
        ApiResponse<List<T>> response = ApiResponse.<List<T>>builder()
                .status(status)
                .data(page.getContent())
                .paging(paging)
                .build();

        // return
        return ResponseEntity.status(httpStatus).body(response);

    }


    //build error response
    public static ResponseEntity<ErrorResponse> buildErrorResponse(
            HttpStatus httpStatus,
            String message,
            List<String> errors
    ){
        StatusResponse status = StatusResponse.builder()
                .code(httpStatus.value())
                .description(message)
                .build();

        //Data
        ErrorResponse response = ErrorResponse.builder()
                .status(status)
                .errors(errors)
                .build();

        return ResponseEntity.status(httpStatus).body(response);
    }
}

