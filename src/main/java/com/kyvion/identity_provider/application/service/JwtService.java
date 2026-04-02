package com.kyvion.identity_provider.application.service;

import com.kyvion.identity_provider.domain.entity.User;

public interface JwtService {
    String generateToken(User user);
}
