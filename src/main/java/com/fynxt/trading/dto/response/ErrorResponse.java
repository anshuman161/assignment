package com.fynxt.trading.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class ErrorResponse {

    private String message;

    private int status;

    private List<String> errors;

    private LocalDateTime timestamp;
}