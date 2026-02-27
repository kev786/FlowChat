package com.flowchat.api_gateway.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.servers.Server;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "FlowChat API Gateway",
                version = "1.0",
                description = "Gateway central de FlowChat"
        ),
        servers = {
                @Server(url = "http://localhost:8080", description = "Gateway Server")
        }
)
public class SwaggerConfig {
}