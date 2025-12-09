package com.indraJuliawan.todoretrofitapp;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;

public interface ApiInterface {

    @GET("get_todo.php")
    Call<TodoResponse> getTodos();

    @POST("add_todo.php")
    Call<ApiResponse> addTodo(@Body TodoRequest request);

    @PUT("update_todo.php")
    Call<ApiResponse> updateTodo(@Body TodoRequest request);

    @DELETE("delete_todo.php")
    Call<ApiResponse> deleteTodo(@Body TodoRequest request);
}