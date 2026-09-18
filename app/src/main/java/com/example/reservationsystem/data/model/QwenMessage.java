package com.example.reservationsystem.data.model;

public class QwenMessage {
    private String role;
    private String content;

    public QwenMessage() {}

    public QwenMessage(String role, String content) {
        this.role = role;
        this.content = content;
    }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}
