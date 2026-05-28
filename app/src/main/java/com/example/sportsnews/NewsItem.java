package com.example.sportsnews;

public class NewsItem {
    public int id;
    public String title;
    public String description;
    public String category;
    public int color;

    public NewsItem(int id, String title, String description, String category, int color) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.category = category;
        this.color = color;
    }
}