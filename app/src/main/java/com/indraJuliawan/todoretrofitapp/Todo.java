package com.indraJuliawan.todoretrofitapp;
import com.google.gson.annotations.SerializedName;

public class Todo {

        @SerializedName("id")
        private int id;

        @SerializedName("title")
        private String title;

        @SerializedName("created_at")
        private String createdAt;

        // Constructor
        public Todo(int id, String title, String createdAt) {
            this.id = id;
            this.title = title;
            this.createdAt = createdAt;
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

        public String getCreatedAt() {
            return createdAt;
        }

        public void setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
        }
    }
