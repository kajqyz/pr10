package com.website.linenshop.model;

import java.util.ArrayList;
import java.util.List;

public class CartModel {
    private List<CartItem> items = new ArrayList<>();
    private Integer totalPrice = 0;

    public void addItem(ProductModel product, int quantity) {
        for (CartItem item : items) {
            if (item.getProduct().getId().equals(product.getId())) {
                item.setQuantity(item.getQuantity() + quantity);
                calculateTotalPrice();
                return;
            }
        }

        CartItem newItem = new CartItem();
        newItem.setProduct(product);
        newItem.setQuantity(quantity);
        items.add(newItem);
        calculateTotalPrice();
    }

    public void removeItem(int productId) {
        items.removeIf(item -> item.getProduct().getId() == productId);
        calculateTotalPrice();
    }

    public void updateQuantity(int productId, int quantity) {
        for (CartItem item : items) {
            if (item.getProduct().getId() == productId) {
                item.setQuantity(quantity);
                calculateTotalPrice();
                return;
            }
        }
    }

    public void clear() {
        items.clear();
        totalPrice = 0;
    }

    private void calculateTotalPrice() {
        totalPrice = 0;
        for (CartItem item : items) {
            totalPrice += item.getProduct().getPrice() * item.getQuantity();
        }
    }

    public List<CartItem> getItems() {
        return items;
    }

    public void setItems(List<CartItem> items) {
        this.items = items;
        calculateTotalPrice();
    }

    public Integer getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Integer totalPrice) {
        this.totalPrice = totalPrice;
    }

    public int getTotalItems() {
        return items.stream().mapToInt(CartItem::getQuantity).sum();
    }
}