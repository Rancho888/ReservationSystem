package com.example.reservationsystem.data.model;

import java.util.List;

public class Order {
    private long id = 0;
    private long userId;
    private long shopId;
    private String shopName;
    private List<CartItem> items;
    private double deliveryFee;
    private double totalPrice;
    private String address;
    private long createTime = System.currentTimeMillis();

    public Order() {}

    public Order(long userId, long shopId, String shopName, List<CartItem> items,
                 double deliveryFee, double totalPrice, String address) {
        this.userId = userId;
        this.shopId = shopId;
        this.shopName = shopName;
        this.items = items;
        this.deliveryFee = deliveryFee;
        this.totalPrice = totalPrice;
        this.address = address;
        this.createTime = System.currentTimeMillis();
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public long getUserId() { return userId; }
    public void setUserId(long userId) { this.userId = userId; }
    public long getShopId() { return shopId; }
    public void setShopId(long shopId) { this.shopId = shopId; }
    public String getShopName() { return shopName; }
    public void setShopName(String shopName) { this.shopName = shopName; }
    public List<CartItem> getItems() { return items; }
    public void setItems(List<CartItem> items) { this.items = items; }
    public double getDeliveryFee() { return deliveryFee; }
    public void setDeliveryFee(double deliveryFee) { this.deliveryFee = deliveryFee; }
    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public long getCreateTime() { return createTime; }
    public void setCreateTime(long createTime) { this.createTime = createTime; }
}
