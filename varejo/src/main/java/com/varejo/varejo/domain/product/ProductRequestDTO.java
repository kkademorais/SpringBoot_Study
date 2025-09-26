package com.varejo.varejo.domain.product;

public record ProductRequestDTO(
        String name,
        Double unityPrice,
        int quantity
){}
