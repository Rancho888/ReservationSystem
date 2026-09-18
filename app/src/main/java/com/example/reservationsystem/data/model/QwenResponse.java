package com.example.reservationsystem.data.model;

import java.util.List;

/**
 * OpenAI兼容格式的响应体
 */
public class QwenResponse {
    private List<QwenChoice> choices;
    private QwenError error;

    public QwenResponse() {}

    public String getContent() {
        if (choices != null && !choices.isEmpty()) {
            QwenChoice first = choices.get(0);
            if (first != null && first.getMessage() != null) {
                return first.getMessage().getContent();
            }
        }
        return null;
    }

    public List<QwenChoice> getChoices() { return choices; }
    public void setChoices(List<QwenChoice> choices) { this.choices = choices; }
    public QwenError getError() { return error; }
    public void setError(QwenError error) { this.error = error; }
}
