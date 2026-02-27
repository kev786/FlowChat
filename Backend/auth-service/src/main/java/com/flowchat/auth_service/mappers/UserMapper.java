package com.flowchat.auth_service.mappers;

import com.flowchat.auth_service.dto.AuthResponse;
import com.flowchat.auth_service.dto.RegisterRequest;
import com.flowchat.auth_service.entities.User;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserMapper {

    private final ModelMapper modelMapper;

    public User toEntity(RegisterRequest request) {
        return modelMapper.map(request, User.class);
    }

    public AuthResponse toAuthResponse(User user, String token) {
        AuthResponse response = modelMapper.map(user, AuthResponse.class);
        response.setAccessToken(token);
        return response;
    }
}
