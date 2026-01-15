package com.jayne.explore.sping.orderservice;

//import com.practice.microservices.order.stubs.InventoryClientStub;
import com.jayne.explore.sping.orderservice.stubs.InventoryClientStub;
import io.restassured.RestAssured;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.cloud.contract.wiremock.AutoConfigureWireMock;
import org.testcontainers.containers.MySQLContainer;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

//@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@AutoConfigureWireMock(port=0)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class OrderserviceApplicationTests {

    @ServiceConnection
    static MySQLContainer mySQLContainer = new MySQLContainer("mysql:8.0")
            .withDatabaseName("order_service")
            .withUsername("root")
            .withPassword("rootpassword");

    @LocalServerPort
    private Integer port;

    @BeforeEach
    void setup() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = port;
    }

    static {
        mySQLContainer.start();
    }

    @Test
    void shouldSubmitOrder() {
        String submitOrderJson = """
                {
                    "customerId": "1",
                    "sku": "iphone_11",
                    "userDetail": {
                      "firstName": "Jane",
                      "lastName": "Doe",
                      "email": "jane.doe@example.com"
                    },
                    "price": 899.99,
                    "quantity": 1
                }
				""";

        InventoryClientStub.stubInventoryCall("iphone_11", 1L);

        RestAssured.given()
                .contentType("application/json")
                .body(submitOrderJson)
                .when()
                .post("/api/order")
                .then()
                .statusCode(201)
                .body("customerId", Matchers.equalTo("1"))
                .body("sku", Matchers.equalTo("iphone_11"))
                .body("quantity", Matchers.equalTo(1))
                .body("price", Matchers.equalTo(899.99F));
    }
}
