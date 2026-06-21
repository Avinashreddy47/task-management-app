package com.taskapp.exception;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ErrorDetails {
    private long timestamp;
    private int status;
    private String error;
    private String message;
    private String path;
}
