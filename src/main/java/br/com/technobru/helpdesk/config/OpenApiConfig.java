package br.com.technobru.helpdesk.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI configurarOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("TechnoBru Help Desk API")
                        .description(
                            "API REST para gerenciamento de chamados técnicos"
                        )
                        .version("2.0.0-SNAPSHOT"));
    }
}