package com.example.demo.dto;
import java.util.List;

public class PurchaseRequest {
    private List<CartItemDto> items;

    public List<CartItemDto> getItems() { return items; }
    public void setItems(List<CartItemDto> items) { this.items = items; }
}