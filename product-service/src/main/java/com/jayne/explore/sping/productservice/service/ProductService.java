package com.jayne.explore.sping.productservice.service;

import com.jayne.explore.sping.productservice.dto.ProductRequest;
import com.jayne.explore.sping.productservice.dto.ProductResponse;
import com.jayne.explore.sping.productservice.entity.Product;
import com.jayne.explore.sping.productservice.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    private final ProductRepository productRepository;

    public ProductResponse createProdcut(ProductRequest productRequest) {
        Product product = Product.builder()
                .sku(productRequest.sku())
                .name(productRequest.name())
                .desc(productRequest.desc())
                .price(new BigDecimal(productRequest.price()))
                .build();

        Product saved = productRepository.save(product);
        log.info("Product created successful.");

        log.info("saved.getPrice() type: " + (saved.getPrice() instanceof BigDecimal));

        return new ProductResponse(saved.getId(), saved.getSku(), saved.getName()
                                    , saved.getDesc(), saved.getPrice()+"");
    }

    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(
                        product -> new ProductResponse(product.getId(), product.getSku()
                                , product.getName(), product.getDesc(), ""+product.getPrice())
                )
                .toList();
    }

}