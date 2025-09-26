package com.varejo.varejo.domain.product;

public record ProductResponseDTO(
        String id,
        String name,
        Double unityPrice,
        Integer quantity,
        Double value
){
    public ProductResponseDTO(Product product){
        this(product.getId(), product.getName(), product.getUnityPrice(), product.getQuantity(), product.getValue());
    }
}
