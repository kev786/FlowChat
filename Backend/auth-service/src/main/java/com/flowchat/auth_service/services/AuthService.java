package com.flowchat.auth_service.services;

import com.flowchat.auth_service.dto.AuthResponse;
import com.flowchat.auth_service.dto.LoginRequest;
import com.flowchat.auth_service.dto.RegisterRequest;
import java.util.List;
import java.util.UUID;

public interface AuthService {
    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    void forgotPassword(String email);

    void resetPassword(String token, String newPassword);

    List<AuthResponse> getPendingUsers();

    void approveUser(UUID userId);
}
