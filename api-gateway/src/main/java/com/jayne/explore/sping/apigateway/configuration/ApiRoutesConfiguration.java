package com.jayne.explore.sping.apigateway.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.server.mvc.filter.CircuitBreakerFilterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.web.servlet.function.*;

import java.net.URI;

import static org.springframework.cloud.gateway.server.mvc.filter.FilterFunctions.setPath;
import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;

@Configuration
public class ApiRoutesConfiguration {

    @Value("${product.service.url}")
    private String productServiceUrl;
    @Value("${order.service.url}")
    private String orderServiceUrl;
    @Value("${inventory.service.url}")
    private String inventoryServiceUrl;

    /**
     * aggregate services endpoints
     * @return
     */
    @Bean
    public RouterFunction<ServerResponse> productServiceRoute() {

        return route("product-service")
                .route(RequestPredicates.path("/api/product")
                        , HandlerFunctions.http(productServiceUrl))
                .filter(CircuitBreakerFilterFunctions.circuitBreaker("productServiceCircuitBreaker"
                                                                , URI.create("forward:/fallbackRoute")))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> orderServiceRoute() {

        return route("order-seervice")
                .route(RequestPredicates.path("/api/order")
                        , HandlerFunctions.http(orderServiceUrl))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> inventoryServiceRoute() {

        return route("inventory-service")
                .route(RequestPredicates.path("/api/inventory")
                        , HandlerFunctions.http(inventoryServiceUrl))
                .build();
    }

    /**
     * aggregate services swagger docs
     * @return
     */
    @Bean
    public RouterFunction<ServerResponse> productServiceSwaggerRoute() {

        return route("product-service-swagger")
                .route(RequestPredicates.path("/aggregate/product-service/v3/api-docs")
                        , HandlerFunctions.http(productServiceUrl))
                .filter(setPath("v3/api-docs"))
                .build();
    }
    /**
     * what filter(setPath("/api-docs")) does
     * http://localhost:8085/aggregate/product-service/v3/api-docs -> http://localhost:8085/api-docs
     */


    @Bean
    public RouterFunction<ServerResponse> orderServiceSwaggerRoute() {

        return route("order-service-swagger")
                .route(RequestPredicates.path("/aggregate/order-service/v3/api-docs")
                        , HandlerFunctions.http(orderServiceUrl))
                .filter(setPath("v3/api-docs"))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> inventoryServiceSwaggerRoute() {

        return route("inventory-service-swagger")
                .route(RequestPredicates.path("/aggregate/inventory-service/v3/api-docs")
                        , HandlerFunctions.http(inventoryServiceUrl))
                .filter(setPath("v3/api-docs"))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> inventoryServiceRouteAll() {

        RouterFunction<ServerResponse> routerFunction = route("inventory_service")
                .route(RequestPredicates.path("/api/inventory/all")
                        , HandlerFunctions.http(inventoryServiceUrl))
                .build();

        return routerFunction;
    }

    /***
     * fallback route
     */
    @Bean
    public RouterFunction<ServerResponse> fallbackRoute() {
        return route("fallbackRoute")
                .GET("/fallbackRoute"
                        , request -> ServerResponse.status(HttpStatus.SERVICE_UNAVAILABLE)
                                .body("Service Unabailable, please try again."))
                .build();
    }
}
