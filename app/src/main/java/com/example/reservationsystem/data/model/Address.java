package com.example.reservationsystem.data.model;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "addresses")
public class Address {
    @PrimaryKey(autoGenerate = true)
    private long id;

    private long userId;
    private String name;
    private String phone;
    private String detail;

    public Address() {}

    @Ignore
    public Address(long userId, String name, String phone, String detail) {
        this.userId = userId;
        this.name = name;
        this.phone = phone;
        this.detail = detail;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public long getUserId() { return userId; }
    public void setUserId(long userId) { this.userId = userId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getDetail() { return detail; }
    public void setDetail(String detail) { this.detail = detail; }
}
