package com.flowchat.api_gateway;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication(scanBasePackages = { "com.flowchat.api_gateway", "com.flowchat.common" })
public class ApiGatewayApplication {

	static {
		// Charger le fichier .env
		Dotenv dotenv = Dotenv.configure()
				.directory("/home/kevin/Documents/PROJET/FlowChat/Backend/api-gateway")
				.ignoreIfMissing()
				.load();
		dotenv.entries().forEach(entry -> System.setProperty(entry.getKey(), entry.getValue()));
	}

	public static void main(String[] args) {
		SpringApplication.run(ApiGatewayApplication.class, args);
	}

}
