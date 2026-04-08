package com.careercompass.backend.dto;

import jakarta.validation.constraints.NotBlank;

public class QuestionRequest {

    @NotBlank
    private String id;

    @NotBlank
    private String text;

    @NotBlank
    private String category;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
