package com.easytask.apigateway.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {
    
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("EasyTask API Gateway")
                        .description("Gateway da API para o sistema EasyTask - Centraliza todas as rotas dos microsserviços")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("EasyTask Team")
                                .email("support@easytask.com")
                                .url("https://easytask.com"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8085")
                                .description("API Gateway (Desenvolvimento)"),
                        new Server()
                                .url("http://localhost:8085/api/users")
                                .description("User Service via Gateway"),
                        new Server()
                                .url("http://localhost:8085/api/tasks")
                                .description("Task Service via Gateway"),
                        new Server()
                                .url("http://localhost:8085/api/notifications")
                                .description("Notification Service via Gateway")
                ));
    }
}
