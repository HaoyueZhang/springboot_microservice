package com.jayne.explore.sping.orderservice;

import org.springframework.boot.SpringApplication;
import org.testcontainers.utility.TestcontainersConfiguration;

public class TestOrderserviceApplication {

    public static void main(String[] args) {

        SpringApplication.from(OrderServiceApplication::main).with(TestcontainersConfiguration.class)
                .run(args);
        /*SpringApplication.from(OrderserviceApplication::main).with(TestcontainersConfiguration.class)
                .run(args);*/
    }

}