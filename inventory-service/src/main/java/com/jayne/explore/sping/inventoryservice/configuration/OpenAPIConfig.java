package com.jayne.explore.sping.inventoryservice.configuration;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAPIConfig {
    @Bean
    public OpenAPI inventoryServiceAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Inventory Service API")
                        .description("This is the REST API for Inventory Service")
                        .version("v1.0.0")
                        .license(new License().name("InventoryService microservices")))
                .externalDocs(new ExternalDocumentation()
                        .description("You can refer to the inventory Service Wiki Documentation")
                        .url("https://inventory-service-dummy-url.com/docs"));
    }
}
