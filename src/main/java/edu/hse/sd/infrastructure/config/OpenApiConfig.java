package edu.hse.sd.infrastructure.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Value;

@Configuration
public class OpenApiConfig {
    @Value("${app.name}")
    private String title;
    @Value("${app.description}")
    private String description;
    @Value("${app.api.version}")
    private String apiVersion;
    @Value("${app.contact.email}")
    private String contactEmail;

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title(title)
                        .description(description)
                        .version(apiVersion)
                        .license(new License()
                                .name("")
                                .url(""))
                        .termsOfService("")
                        .contact(new Contact()
                                .name("Me, myself and I")
                                .email(contactEmail)))
                .externalDocs(new ExternalDocumentation()
                        .description("Docs fo Zoo Managment System")
                        .url("mailto:" + contactEmail));
    }
}