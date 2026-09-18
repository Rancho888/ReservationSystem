package com.example.reservationsystem.data.model;

public class CartItem {
    private MenuItem menuItem;
    private int quantity = 1;
    private long shopId = 0;

    public CartItem() {}

    public CartItem(MenuItem menuItem, int quantity, long shopId) {
        this.menuItem = menuItem;
        this.quantity = quantity;
        this.shopId = shopId;
    }

    public double getSubtotal() {
        return menuItem.getPrice() * quantity;
    }

    public MenuItem getMenuItem() { return menuItem; }
    public void setMenuItem(MenuItem menuItem) { this.menuItem = menuItem; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public long getShopId() { return shopId; }
    public void setShopId(long shopId) { this.shopId = shopId; }
}
