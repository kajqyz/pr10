package com.website.linenshop.model;

public class CartItem {
    private ProductModel product;
    private Integer quantity;

    public CartItem() {
    }

    public CartItem(ProductModel product, Integer quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public ProductModel getProduct() {
        return product;
    }

    public void setProduct(ProductModel product) {
        this.product = product;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Integer getSubtotal() {
        return product.getPrice() * quantity;
    }
}