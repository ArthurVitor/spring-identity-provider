package com.kyvion.identity_provider.presentation.controller;


import com.kyvion.identity_provider.application.command.Auth.LoginRequestCommand;
import com.kyvion.identity_provider.application.command.Auth.RegisterRequestCommand;
import com.kyvion.identity_provider.application.context.NotificationContext;
import com.kyvion.identity_provider.application.dto.ApiResponseDto;
import com.kyvion.identity_provider.application.dto.Auth.LoginResponseDto;
import com.kyvion.identity_provider.application.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController extends BaseApiController {
    private final AuthService authService;

    protected AuthController(NotificationContext notificationContext, AuthService authService) {
        super(notificationContext);
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponseDto<LoginResponseDto>> login(@RequestBody LoginRequestCommand command) {
        return result(authService.login(command), HttpStatus.OK);
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponseDto<Boolean>> register(@RequestBody RegisterRequestCommand command) {
        return result(authService.register(command), HttpStatus.CREATED);
    }
}
