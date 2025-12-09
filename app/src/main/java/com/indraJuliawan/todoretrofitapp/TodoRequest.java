package com.indraJuliawan.todoretrofitapp;

public class TodoRequest {
    private int id;
    private String title;

    public TodoRequest(int id, String title) {
        this.id = id;
        this.title = title;
    }

    public TodoRequest(String title) {
        this.title = title;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
