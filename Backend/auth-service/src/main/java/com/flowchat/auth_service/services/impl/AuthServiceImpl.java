package com.flowchat.auth_service.services.impl;

import com.flowchat.auth_service.dto.AuthResponse;
import com.flowchat.auth_service.dto.LoginRequest;
import com.flowchat.auth_service.dto.RegisterRequest;
import com.flowchat.auth_service.entities.PasswordResetToken;
import com.flowchat.auth_service.entities.User;
import com.flowchat.common.enums.Role;
import com.flowchat.auth_service.exceptions.AuthException;
import com.flowchat.auth_service.mappers.UserMapper;
import com.flowchat.auth_service.repositories.PasswordResetTokenRepository;
import com.flowchat.auth_service.repositories.UserRepository;
import com.flowchat.auth_service.services.AuthService;
import com.flowchat.auth_service.services.MailService;
import com.flowchat.common.utils.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordResetTokenRepository passwordResetTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final JwtUtils jwtUtils;
    private final MailService mailService;

    @Override
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new AuthException("Cet email est déjà utilisé", HttpStatus.BAD_REQUEST);
        }

        User user = userMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // Approbation automatique pour les étudiants, manuelle pour les profs/admins
        user.setApproved(request.getRole() == Role.STUDENT);

        User savedUser = userRepository.save(user);

        String token = generateToken(savedUser);
        return userMapper.toAuthResponse(savedUser, token);
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new AuthException("Identifiants incorrects", HttpStatus.UNAUTHORIZED));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new AuthException("Identifiants incorrects", HttpStatus.UNAUTHORIZED);
        }

        if (!user.isApproved()) {
            throw new AuthException("Votre compte est en attente d'approbation par l'administration",
                    HttpStatus.FORBIDDEN);
        }

        String token = generateToken(user);
        return userMapper.toAuthResponse(user, token);
    }

    @Override
    public void forgotPassword(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new AuthException("Aucun utilisateur trouvé avec cet email", HttpStatus.NOT_FOUND));

        // Delete any existing token for this user
        passwordResetTokenRepository.findByUser(user).ifPresent(passwordResetTokenRepository::delete);

        String token = UUID.randomUUID().toString();
        PasswordResetToken resetToken = PasswordResetToken.builder()
                .token(token)
                .user(user)
                .expiryDate(LocalDateTime.now().plusMinutes(15))
                .build();

        passwordResetTokenRepository.save(resetToken);

        mailService.sendResetPasswordEmail(user.getEmail(), token);
    }

    @Override
    public void resetPassword(String token, String newPassword) {
        PasswordResetToken resetToken = passwordResetTokenRepository.findByToken(token)
                .orElseThrow(() -> new AuthException("Token de réinitialisation invalide", HttpStatus.BAD_REQUEST));

        if (resetToken.getExpiryDate().isBefore(LocalDateTime.now())) {
            passwordResetTokenRepository.delete(resetToken);
            throw new AuthException("Le token de réinitialisation a expiré", HttpStatus.BAD_REQUEST);
        }

        User user = resetToken.getUser();
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);

        passwordResetTokenRepository.delete(resetToken);
    }

    @Override
    public List<AuthResponse> getPendingUsers() {
        return userRepository.findByIsApprovedFalse().stream()
                // On réutilise toAuthResponse sans token car on veut juste les infos de
                // l'utilisateur
                .map(user -> userMapper.toAuthResponse(user, null))
                .toList();
    }

    @Override
    public void approveUser(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new AuthException("Utilisateur non trouvé", HttpStatus.NOT_FOUND));

        if (user.isApproved()) {
            throw new AuthException("Cet utilisateur est déjà approuvé", HttpStatus.BAD_REQUEST);
        }

        user.setApproved(true);
        userRepository.save(user);
    }

    private String generateToken(User user) {
        Map<String, Object> extraClaims = new HashMap<>();
        extraClaims.put("role", user.getRole().name());
        extraClaims.put("firstName", user.getFirstName());
        extraClaims.put("lastName", user.getLastName());
        return jwtUtils.generateToken(user.getEmail(), extraClaims);
    }
}
