package com.example.reservationsystem.data.model;

import java.util.List;

public class Shop {
    private long id;
    private String name;
    private int imageResId;
    private int monthlySales;
    private double minOrderPrice;
    private double deliveryFee;
    private String deliveryTime;
    private String notice;
    private String welfareTag = "福利";
    private String welfareDesc = "";
    private List<MenuItem> menuItems;

    public Shop() {}

    public Shop(long id, String name, int imageResId, int monthlySales, double minOrderPrice,
                double deliveryFee, String deliveryTime, String notice, String welfareTag,
                String welfareDesc, List<MenuItem> menuItems) {
        this.id = id;
        this.name = name;
        this.imageResId = imageResId;
        this.monthlySales = monthlySales;
        this.minOrderPrice = minOrderPrice;
        this.deliveryFee = deliveryFee;
        this.deliveryTime = deliveryTime;
        this.notice = notice;
        this.welfareTag = welfareTag;
        this.welfareDesc = welfareDesc;
        this.menuItems = menuItems;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getImageResId() { return imageResId; }
    public void setImageResId(int imageResId) { this.imageResId = imageResId; }
    public int getMonthlySales() { return monthlySales; }
    public void setMonthlySales(int monthlySales) { this.monthlySales = monthlySales; }
    public double getMinOrderPrice() { return minOrderPrice; }
    public void setMinOrderPrice(double minOrderPrice) { this.minOrderPrice = minOrderPrice; }
    public double getDeliveryFee() { return deliveryFee; }
    public void setDeliveryFee(double deliveryFee) { this.deliveryFee = deliveryFee; }
    public String getDeliveryTime() { return deliveryTime; }
    public void setDeliveryTime(String deliveryTime) { this.deliveryTime = deliveryTime; }
    public String getNotice() { return notice; }
    public void setNotice(String notice) { this.notice = notice; }
    public String getWelfareTag() { return welfareTag; }
    public void setWelfareTag(String welfareTag) { this.welfareTag = welfareTag; }
    public String getWelfareDesc() { return welfareDesc; }
    public void setWelfareDesc(String welfareDesc) { this.welfareDesc = welfareDesc; }
    public List<MenuItem> getMenuItems() { return menuItems; }
    public void setMenuItems(List<MenuItem> menuItems) { this.menuItems = menuItems; }
}
