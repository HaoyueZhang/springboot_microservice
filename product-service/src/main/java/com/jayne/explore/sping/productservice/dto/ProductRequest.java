package com.jayne.explore.sping.productservice.dto;

import java.math.BigDecimal;

public record ProductRequest(String sku, String name, String desc, String price) {

}
