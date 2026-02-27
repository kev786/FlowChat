package com.flowchat.auth_service.services;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MailService {

    private final JavaMailSender mailSender;

    public void sendResetPasswordEmail(String to, String token) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("flowchat89@gmail.com");
        message.setTo(to);
        message.setSubject("Réinitialisation de votre mot de passe FlowChat");
        message.setText("Bonjour,\n\n" +
                "Vous avez demandé la réinitialisation de votre mot de passe.\n" +
                "Utilisez le code suivant pour réinitialiser votre mot de passe : " + token + "\n\n" +
                "Ce code expirera dans 15 minutes.\n\n" +
                "Si vous n'êtes pas à l'origine de cette demande, veuillez ignorer cet email.\n\n" +
                "L'équipe FlowChat");

        mailSender.send(message);
    }
}
