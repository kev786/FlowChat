package com.flowchat.auth_service.controllers;

import com.flowchat.auth_service.dto.*;
import com.flowchat.auth_service.services.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Endpoints de gestion de l'authentification et des mots de passe")
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "Inscription d'un nouvel utilisateur", description = "Permet de créer un compte avec un rôle spécifique. Les étudiants sont approuvés automatiquement, les autres nécessitent une validation Admin.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Utilisateur créé avec succès (et token JWT retourné)"),
            @ApiResponse(responseCode = "400", description = "Données invalides ou email déjà utilisé")
    })
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @Operation(summary = "Connexion utilisateur", description = "Vérifie les identifiants et retourne un token JWT. Le compte doit être approuvé.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Connexion réussie (token JWT retourné)"),
            @ApiResponse(responseCode = "401", description = "Identifiants incorrects"),
            @ApiResponse(responseCode = "403", description = "Compte non approuvé par l'administration")
    })
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @Operation(summary = "Mot de passe oublié", description = "Génère un token de réinitialisation et l'envoie par email si l'utilisateur existe.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Mail envoyé (ou ignoré silencieusement si email non trouvé)")
    })
    @PostMapping("/forgot-password")
    public ResponseEntity<Map<String, String>> forgotPassword(@Valid @RequestBody ForgotPasswordRequest request) {
        authService.forgotPassword(request.getEmail());
        return ResponseEntity
                .ok(Map.of("message", "Si un compte existe pour cet email, un lien de réinitialisation a été envoyé."));
    }

    @Operation(summary = "Réinitialiser le mot de passe", description = "Valide le token reçu par email et met à jour le mot de passe de l'utilisateur.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Mot de passe modifié avec succès"),
            @ApiResponse(responseCode = "400", description = "Token invalide ou expiré")
    })
    @PostMapping("/reset-password")
    public ResponseEntity<Map<String, String>> resetPassword(@Valid @RequestBody ResetPasswordRequest request) {
        authService.resetPassword(request.getToken(), request.getNewPassword());
        return ResponseEntity.ok(Map.of("message", "Votre mot de passe a été réinitialisé avec succès."));
    }
}
