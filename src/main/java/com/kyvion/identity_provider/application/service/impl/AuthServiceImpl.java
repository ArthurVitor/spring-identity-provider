package com.kyvion.identity_provider.application.service.impl;

import com.kyvion.identity_provider.application.command.Auth.LoginRequestCommand;
import com.kyvion.identity_provider.application.command.Auth.RegisterRequestCommand;
import com.kyvion.identity_provider.application.context.NotificationContext;
import com.kyvion.identity_provider.application.dto.Auth.LoginResponseDto;
import com.kyvion.identity_provider.application.service.AuthService;
import com.kyvion.identity_provider.application.service.JwtService;
import com.kyvion.identity_provider.domain.entity.User;
import com.kyvion.identity_provider.domain.enums.UserRoleEnum;
import com.kyvion.identity_provider.domain.repository.UserRepository;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl extends BaseService implements AuthService {
    private final UserRepository userRepository;
    private final JwtService jwtService;

    public AuthServiceImpl(NotificationContext notificationContext, UserRepository userRepository, JwtService jwtService) {
        super(notificationContext);
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    @Override
    public LoginResponseDto login(LoginRequestCommand command) {
        User user = this.userRepository.findByEmail(command.email());
        if (user == null) {
          notify(String.format("User with email %s not found", command.email()));
          return null;
        }

        if (!BCrypt.checkpw(command.password(), user.getPassword())) {
            notify("Password Incorrect");
            return null;
        }

        return new LoginResponseDto(this.jwtService.generateToken(user));
    }

    @Override
    public boolean register(RegisterRequestCommand command) {
        String hashPassword = BCrypt.hashpw(command.password(), BCrypt.gensalt());
        User user = new User(command.name(), command.email(), hashPassword, UserRoleEnum.USER);
        userRepository.save(user);
        return true;
    }
}
