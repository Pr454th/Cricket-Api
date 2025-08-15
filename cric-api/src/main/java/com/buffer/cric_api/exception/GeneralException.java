package com.buffer.cric_api.exception;

import lombok.Data;

@Data
public class GeneralException extends RuntimeException{
    private String errorCode;

    public GeneralException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }
}
