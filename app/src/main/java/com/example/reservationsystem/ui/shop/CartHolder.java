package com.example.reservationsystem.ui.shop;

import java.util.ArrayList;
import java.util.List;

/**
 * 用于在Activity间传递购物车数据的单例Holder
 */
public class CartHolder {

    private static CartHolder instance;

    private List<com.example.reservationsystem.data.model.CartItem> cartItems = new ArrayList<>();
    private long shopId = 0;
    private String shopName = "";
    private double deliveryFee = 0.0;

    private CartHolder() {}

    public static synchronized CartHolder getInstance() {
        if (instance == null) {
            instance = new CartHolder();
        }
        return instance;
    }

    public static void clear() {
        if (instance != null) {
            instance.cartItems = new ArrayList<>();
            instance.shopId = 0;
            instance.shopName = "";
            instance.deliveryFee = 0.0;
        }
    }

    public List<com.example.reservationsystem.data.model.CartItem> getCartItems() {
        return cartItems;
    }

    public void setCartItems(List<com.example.reservationsystem.data.model.CartItem> cartItems) {
        this.cartItems = cartItems != null ? cartItems : new ArrayList<>();
    }

    public long getShopId() {
        return shopId;
    }

    public void setShopId(long shopId) {
        this.shopId = shopId;
    }

    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName != null ? shopName : "";
    }

    public double getDeliveryFee() {
        return deliveryFee;
    }

    public void setDeliveryFee(double deliveryFee) {
        this.deliveryFee = deliveryFee;
    }
}
