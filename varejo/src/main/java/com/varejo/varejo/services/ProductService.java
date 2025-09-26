package com.varejo.varejo.services;

import com.varejo.varejo.domain.product.*;
import com.varejo.varejo.repositories.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){this.productRepository = productRepository;}

        //Post
    public void addProduct(ProductRequestDTO productRequestDTO){
        Product product = new Product(productRequestDTO);
        productRepository.save(product);
    }

        //Get
    public List<ProductResponseDTO> getProducts(){
        return productRepository.findAll()
                .stream()
                .map(product -> new ProductResponseDTO(product))
                .toList();
    }
    public ProductResponseDTO getProductByName(String productName){
        ProductResponseDTO productResponseDTO = new ProductResponseDTO(
                this.productRepository.findAll()
                    .stream()
                    .filter(product -> product.getName().equalsIgnoreCase(productName))
                    .findFirst()
                    .get()
        );
        return productResponseDTO;
    }


        //Put
    public void updateProduct(ProductRequestDTO productRequestDTO){
        Product productUpdate = new Product(productRequestDTO);
        productUpdate.setId(
                this.productRepository.findAll()
                        .stream()
                        .filter(product -> product.getName().equalsIgnoreCase(productUpdate.getName()))
                        .findFirst()
                        .get()
                        .getId()
        );
    this.productRepository.save(productUpdate);
    }

        //Delete
    public void deleteProductByName(String productName){
        Product productDelete = this.productRepository
                                .findAll()
                                .stream()
                                .filter(product -> product.getName().equalsIgnoreCase(productName))
                                .findFirst()
                                .get();

        this.productRepository.delete(productDelete);
    }



}
