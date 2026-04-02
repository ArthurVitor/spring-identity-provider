package com.kyvion.identity_provider.application.dto;

import lombok.Getter;

import java.util.Collections;
import java.util.List;

@Getter
public class ApiResponseDto<T> {
    private final T data;
    private final boolean isSuccess;
    private final List<String> notifications;

    private ApiResponseDto(T data, boolean isSuccess, List<String> notifications) {
        this.data = data;
        this.isSuccess = isSuccess;
        this.notifications = notifications;
    }

    public static <T> ApiResponseDto<T> success(T data) {
        return new ApiResponseDto<>(data, true, Collections.emptyList());
    }

    public static <T> ApiResponseDto<T> failure(List<String> notifications) {
        return new ApiResponseDto<T>(null, false, notifications);
    }
}
