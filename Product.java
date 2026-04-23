package com.example.assignment2_23l_0502;

public class Product {
    String name, price, oldPrice, desc;
    int image;
    boolean isFavorite = false;
int quantity;
    public Product(String name, String price, String oldPrice, String desc,int image) {
        this.name = name;
        this.price = price;
        this.oldPrice = oldPrice;
        this.desc = desc;
        this.image = image;
        this.quantity=1;
    }
}
