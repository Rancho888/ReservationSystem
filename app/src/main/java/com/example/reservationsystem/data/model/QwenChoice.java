package com.example.reservationsystem.data.model;

import com.google.gson.annotations.SerializedName;

public class QwenChoice {
    private QwenMessage message;
    @SerializedName("finish_reason")
    private String finishReason;

    public QwenChoice() {}

    public QwenMessage getMessage() { return message; }
    public void setMessage(QwenMessage message) { this.message = message; }
    public String getFinishReason() { return finishReason; }
    public void setFinishReason(String finishReason) { this.finishReason = finishReason; }
}
