package com.indraJuliawan.todoretrofitapp;

import java.util.List;

public class TodoResponse {
    private boolean status;
    private List<Todo> data;

    public boolean isStatus() {
        return status;
    }

    public List<Todo> getData() {
        return data;
    }
}
