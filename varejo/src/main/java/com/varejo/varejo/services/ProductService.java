package com.varejo.varejo.services;

import com.varejo.varejo.domain.product.*;
import com.varejo.varejo.repositories.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){this.productRepository = productRepository;}

    public void addProduct(ProductRequestDTO productRequestDTO){
        Product product = new Product(productRequestDTO);
        productRepository.save(product);
    }

    public List<ProductResponseDTO> getProducts(){
        return productRepository.findAll()
                .stream()
                .map(product -> new ProductResponseDTO(product))
                .toList();
    }


}
