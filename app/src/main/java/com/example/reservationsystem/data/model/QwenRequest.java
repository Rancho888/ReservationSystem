package com.example.reservationsystem.data.model;

import java.util.List;

/**
 * OpenAI兼容格式的请求体
 * DashScope compatible-mode 端点使用此格式
 */
public class QwenRequest {
    private String model = "qwen-plus";
    private List<QwenMessage> messages;

    public QwenRequest() {}

    public QwenRequest(String model, List<QwenMessage> messages) {
        this.model = model;
        this.messages = messages;
    }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public List<QwenMessage> getMessages() { return messages; }
    public void setMessages(List<QwenMessage> messages) { this.messages = messages; }
}
