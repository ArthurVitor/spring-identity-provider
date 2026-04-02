package com.kyvion.identity_provider.application.command.Auth;


public record LoginRequestCommand(String email, String password) {
}
