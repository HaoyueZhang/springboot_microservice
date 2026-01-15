package com.jayne.explore.sping.productservice.controller;

import com.jayne.explore.sping.productservice.dto.ProductRequest;
import com.jayne.explore.sping.productservice.dto.ProductResponse;
import com.jayne.explore.sping.productservice.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
@Slf4j
public class ProductController {

    private final ProductService productService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse CreateProduct(@RequestBody ProductRequest productRequest) {
        ProductResponse productResponse = productService.createProdcut(productRequest);

        log.info("productResponse.price() type: " + (new BigDecimal(productResponse.price()) instanceof BigDecimal));

        return productResponse;
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProductResponse> GetAllProducts() {

        // for test time out for circuit breaker
        /*try {
            Thread.sleep(300);
        }
        catch (InterruptedException ex) {
            throw new RuntimeException(ex);
        }*/

        return productService.getAllProducts();
    }
}
