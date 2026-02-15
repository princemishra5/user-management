package com.user.dto;

import lombok.Data;

@Data
public class ResponseDto<T> {
    private String responseCode = "SUCCESS";
    private String errorMessage;
    private T response;
}
