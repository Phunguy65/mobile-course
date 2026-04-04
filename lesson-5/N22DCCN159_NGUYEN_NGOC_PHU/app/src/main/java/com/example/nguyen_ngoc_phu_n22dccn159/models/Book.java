package com.example.nguyen_ngoc_phu_n22dccn159.models;

public class Book {
    private int imageResId;
    private String title;
    private String author;
    private String category;
    private double price;
    private boolean isSelected;

    public Book(int imageResId, String title, String author, String category, double price) {
        this.imageResId = imageResId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.price = price;
        this.isSelected = false;
    }

    public int getImageResId() {
        return imageResId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public boolean isSelected() {
        return isSelected;
    }

    public void setSelected(boolean selected) {
        isSelected = selected;
    }
}
