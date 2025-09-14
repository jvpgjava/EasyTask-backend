package com.easytask.notificationservice.config;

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
                        .title("Notification Service API")
                        .description("API para gerenciamento de notificações do sistema EasyTask")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("EasyTask Team")
                                .email("contato@easytask.com")
                                .url("https://easytask.com"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8084")
                                .description("Servidor de Desenvolvimento"),
                        new Server()
                                .url("https://api.easytask.com")
                                .description("Servidor de Produção")
                ));
    }
}
