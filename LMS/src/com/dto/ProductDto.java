package com.dto;

public record ProductDto (
    int id,
    String name,
    double price,
    String categoryName
){
    @Override
    public String toString() {
        return "ProductDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", categoryName='" + categoryName + '\'' +
                '}';
    }
}
