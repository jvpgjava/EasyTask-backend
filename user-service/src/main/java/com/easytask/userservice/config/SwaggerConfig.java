package com.easytask.userservice.config;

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
                        .title("EasyTask User Service API")
                        .description("API para gerenciamento de usuários do sistema EasyTask")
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
                                .url("http://localhost:8082")
                                .description("Servidor de Desenvolvimento"),
                        new Server()
                                .url("http://localhost:8081/api/users")
                                .description("API Gateway (Desenvolvimento)")
                ));
    }
}
