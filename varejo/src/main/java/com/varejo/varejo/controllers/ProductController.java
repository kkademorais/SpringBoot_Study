package com.varejo.varejo.controllers;

import com.varejo.varejo.domain.product.*;
import com.varejo.varejo.services.ProductService;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController (ProductService productService){this.productService = productService;}

    @PostMapping
    public ResponseEntity addProduct(@RequestBody ProductRequestDTO requestDTO){
        this.productService.addProduct(requestDTO);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<ProductResponseDTO>> getProducts(){
        List<ProductResponseDTO> productList = this.productService.getProducts();
        return ResponseEntity.ok(productList);
    }

    @GetMapping("/{productName}")
    public ResponseEntity<ProductResponseDTO> getProductByName(@PathVariable(name = "productName") String productName){
        return ResponseEntity.ok(this.productService.getProductByName(productName));
    }

    @PutMapping
    public ResponseEntity updateProduct(@RequestBody ProductRequestDTO requestDTO){
        this.productService.updateProduct(requestDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{productName}")
    public ResponseEntity deleteProductByName(@PathVariable(name = "productName") String productName){
        this.productService.deleteProductByName(productName);
        return ResponseEntity.ok().build();
    }


}
