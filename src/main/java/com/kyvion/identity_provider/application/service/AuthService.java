package com.kyvion.identity_provider.application.service;

import com.kyvion.identity_provider.application.command.Auth.LoginRequestCommand;
import com.kyvion.identity_provider.application.command.Auth.RegisterRequestCommand;
import com.kyvion.identity_provider.application.dto.Auth.LoginResponseDto;

public interface AuthService {
    LoginResponseDto login(LoginRequestCommand command);
    boolean register(RegisterRequestCommand command);
}
