package com.example.reservationsystem.data.model;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "order_records")
public class OrderRecord {
    @PrimaryKey(autoGenerate = true)
    private long id;

    private long userId;
    private String shopName;
    private String itemsSummary;
    private double totalPrice;
    private double deliveryFee;
    private String address;
    private String status;
    private long createTime = System.currentTimeMillis();

    public OrderRecord() {}

    @Ignore
    public OrderRecord(long userId, String shopName, String itemsSummary,
                       double totalPrice, double deliveryFee, String address, String status) {
        this.userId = userId;
        this.shopName = shopName;
        this.itemsSummary = itemsSummary;
        this.totalPrice = totalPrice;
        this.deliveryFee = deliveryFee;
        this.address = address;
        this.status = status;
        this.createTime = System.currentTimeMillis();
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public long getUserId() { return userId; }
    public void setUserId(long userId) { this.userId = userId; }
    public String getShopName() { return shopName; }
    public void setShopName(String shopName) { this.shopName = shopName; }
    public String getItemsSummary() { return itemsSummary; }
    public void setItemsSummary(String itemsSummary) { this.itemsSummary = itemsSummary; }
    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
    public double getDeliveryFee() { return deliveryFee; }
    public void setDeliveryFee(double deliveryFee) { this.deliveryFee = deliveryFee; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public long getCreateTime() { return createTime; }
    public void setCreateTime(long createTime) { this.createTime = createTime; }
}
