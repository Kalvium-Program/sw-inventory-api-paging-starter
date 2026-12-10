package com.example.inventory.dto;

import java.math.BigDecimal;

public record ProductRequest(String sku, String name, String category,
                             BigDecimal price, int stock, Long supplierId) {
}
