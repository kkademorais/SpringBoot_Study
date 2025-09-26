package com.varejo.varejo.domain.product;

import jakarta.persistence.*;

@Table(name = "products")
@Entity(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String name;
    private Double unityPrice;
    private int quantity;
    private Double value;

    public Product(){}
    public Product(String name, Double unityPrice, int quantity, Double value){
        this.name = name;
        this.unityPrice = unityPrice;
        this.quantity = quantity;
        this.value = unityPrice * quantity;
    }
    public Product(ProductRequestDTO requestDTO){
        this.name = requestDTO.name();
        this.unityPrice = requestDTO.unityPrice();
        this.quantity = requestDTO.quantity();
        this.value = requestDTO.unityPrice() * requestDTO.quantity();
    }


    public String getId() {return id;}
    public void setId(String id) {this.id = id;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public Double getUnityPrice() {return unityPrice;}
    public void setUnityPrice(Double unityPrice) {this.unityPrice = unityPrice;}

    public int getQuantity() {return quantity;}
    public void setQuantity(int quantity) {this.quantity = quantity;}

    public Double getValue() {return value;}
    public void setValue(Double value) {this.value = value;}


}
