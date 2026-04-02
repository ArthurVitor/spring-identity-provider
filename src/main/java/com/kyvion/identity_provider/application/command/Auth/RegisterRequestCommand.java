package com.kyvion.identity_provider.application.command.Auth;

public record RegisterRequestCommand(String name, String email, String password) {
}
