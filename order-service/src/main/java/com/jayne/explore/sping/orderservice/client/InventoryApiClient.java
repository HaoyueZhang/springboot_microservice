package com.jayne.explore.sping.orderservice.client;

import groovy.util.logging.Slf4j;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
//import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.openfeign.FeignClient;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Feign is a declarative REST client
 * Just define the API as an interface, and Spring generates the implementation
 * url = "${inventory.service.url} - the actual service URL
 * value = "inventory" - logical name for this client
 */
@FeignClient(value = "inventory", url = "${inventory.service.url}")
@Slf4j
public interface InventoryApiClient {

    Logger log = LoggerFactory.getLogger(InventoryApiClient.class);

    @RequestMapping(method = RequestMethod.GET, value = "/api/inventory")
    @CircuitBreaker(name = "inventory", fallbackMethod = "fallbackMethod")
    @Retry(name="inventory")
    boolean isInSock(@RequestParam String sku, @RequestParam Long quantity);

    default boolean fallbackMethod(String sku, Long quantity, Throwable throwable) {
        log.info("Cannot get inventory for productId: {}, failure reason: {}"
                                                    , sku, throwable.getMessage());
        return false;
    }
}
