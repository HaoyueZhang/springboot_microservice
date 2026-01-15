package com.jayne.explore.sping.productservice.dto;

import lombok.Data;

import java.math.BigDecimal;

public record ProductResponse(String id, String sku, String name, String desc, String price) {
}
