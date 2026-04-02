package com.kyvion.identity_provider.presentation.controller;

import com.kyvion.identity_provider.application.context.NotificationContext;
import com.kyvion.identity_provider.application.dto.ApiResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class BaseApiController {
    private final NotificationContext notificationContext;

    protected BaseApiController(NotificationContext notificationContext) {
        this.notificationContext = notificationContext;
    }

    protected final <T> ResponseEntity<ApiResponseDto<T>> result(T data) {
        return result(data, HttpStatus.OK);
    }

    protected final <T> ResponseEntity<ApiResponseDto<T>> result(T data, HttpStatus status) {
        if (!validOperation()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponseDto.failure(notificationContext.getNotifications()));
        }

        return ResponseEntity.status(status).body(ApiResponseDto.success(data));
    }

    private boolean validOperation() {
        return !notificationContext.hasNotifications();
    }
}
