package com.example.reservationsystem.data.model;

public class MenuItem {
    private long id;
    private long shopId;
    private String name;
    private int imageResId;
    private String ingredients;
    private int monthlySales;
    private double price;
    private String description = "";

    public MenuItem() {}

    public MenuItem(long id, long shopId, String name, int imageResId, String ingredients,
                    int monthlySales, double price, String description) {
        this.id = id;
        this.shopId = shopId;
        this.name = name;
        this.imageResId = imageResId;
        this.ingredients = ingredients;
        this.monthlySales = monthlySales;
        this.price = price;
        this.description = description != null ? description : "";
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public long getShopId() { return shopId; }
    public void setShopId(long shopId) { this.shopId = shopId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getImageResId() { return imageResId; }
    public void setImageResId(int imageResId) { this.imageResId = imageResId; }
    public String getIngredients() { return ingredients; }
    public void setIngredients(String ingredients) { this.ingredients = ingredients; }
    public int getMonthlySales() { return monthlySales; }
    public void setMonthlySales(int monthlySales) { this.monthlySales = monthlySales; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
