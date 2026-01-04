package org.example.example_springboot_ecom01.model.dto;

public record OrderItemRequest(
        int productId,
        int quantity
) {
}
