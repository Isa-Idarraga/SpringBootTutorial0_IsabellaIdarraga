package com.docencia.tutorial01.controllers;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public class ProductForm {

    @NotEmpty(message = "The product name is required")
    private String name;

    @Positive(message = "The price must be positive")
    private Double price;
    @NotNull(message = "The price is required")

    @NotEmpty(message = "The description is required")
    private String description;

    @Pattern(regexp = "^(https?://.*)?$", message = "Image must be an HTTP/HTTPS URL")
    private String image;

    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }


    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

}