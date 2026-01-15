package com.jayne.explore.sping.productservice;

import io.restassured.RestAssured;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Import;
import org.testcontainers.containers.MongoDBContainer;

import java.math.BigDecimal;

@Import(TestcontainersConfiguration.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ProductServiceApplicationTests {

    @ServiceConnection
    static MongoDBContainer mongoDBContainer = new MongoDBContainer("mongo:7.0.5");

    @LocalServerPort
    private Integer port;

    @BeforeEach
    void setup() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = port;
    }

    static {
        mongoDBContainer.start();
    }

	@Test
	void contextLoads() {
        String requestBody = """
                {
                    "sku": "iphone_11",
                    "name": "iPhone 11",
                    "desc": "iPhone 11 is a smartphone from Apple.",
                    "price": "899.99"
                }
                """;

        RestAssured.given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post("api/product")
                .then()
                .statusCode(201)
                .body("sku", Matchers.notNullValue())
                .body("name", Matchers.equalTo("iPhone 11"))
                .body("desc", Matchers.equalTo("iPhone 11 is a smartphone from Apple."))
                .body("price", Matchers.equalTo("899.99"));
	}
}
