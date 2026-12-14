package br.com.alta.api.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.StringUtils;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI openAPI(ObjectProvider<AdminBootstrapProperties> adminPropertiesProvider) {
        String description = "Análise Logística de Treinamento e Aptidão";

        AdminBootstrapProperties adminProperties = adminPropertiesProvider.getIfAvailable();
        if (adminProperties != null && adminProperties.enabled()
                && StringUtils.hasText(adminProperties.email())
                && StringUtils.hasText(adminProperties.password())) {
            description += "\n\n**Admin inicial (dev):** email: `" + adminProperties.email()
                    + "` | senha: `" + adminProperties.password() + "`";
        }

        return new OpenAPI()
                .info(new Info().title("Project ALTA API")
                        .description(description)
                        .version("v0.0.1"))
                .externalDocs(new ExternalDocumentation()
                        .description("Project ALTA Documentation")
                        .url("https://github.com/ErikTeles/project-alta"));
    }
}
