package com.flowchat.auth_service;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication(scanBasePackages = { "com.flowchat.auth_service", "com.flowchat.common" })
@EnableDiscoveryClient
public class AuthServiceApplication {

	static {
		// Charger le fichier .env au plus tôt pour qu'il soit disponible même pour les
		// tests
		Dotenv dotenv = Dotenv.configure()
				.directory("/home/kevin/Documents/PROJET/FlowChat/Backend/auth-service")
				.ignoreIfMissing()
				.load();
		dotenv.entries().forEach(entry -> System.setProperty(entry.getKey(), entry.getValue()));
	}

	public static void main(String[] args) {
		SpringApplication.run(AuthServiceApplication.class, args);
	}

}
