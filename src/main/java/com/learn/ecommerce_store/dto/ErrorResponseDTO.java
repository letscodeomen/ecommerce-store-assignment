package com.learn.ecommerce_store.dto;

import lombok.Builder;
import lombok.Data;
import org.springframework.http.HttpStatus;

@Data
@Builder
public class ErrorResponseDTO {
    private HttpStatus status;
    private String message;
}
