package com.indraJuliawan.todoretrofitapp;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {
    private EditText editTextTodo;
    private Button buttonAdd;
    private RecyclerView recyclerViewTodos;
    private ProgressBar progressBar;

    private TodoAdapter adapter;
    private List<Todo> todoList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupRecyclerView();
        loadTodos();

        buttonAdd.setOnClickListener(v -> addTodo());
    }

    private void initViews() {
        editTextTodo = findViewById(R.id.editTextTodo);
        buttonAdd = findViewById(R.id.buttonAdd);
        recyclerViewTodos = findViewById(R.id.recyclerViewTodos);
        progressBar = findViewById(R.id.progressBar);
    }

    private void setupRecyclerView() {
        adapter = new TodoAdapter(todoList, this);
        recyclerViewTodos.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewTodos.setAdapter(adapter);
    }

    private void showLoading(boolean show) {
        progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
        recyclerViewTodos.setVisibility(show ? View.GONE : View.VISIBLE);
    }

    private void loadTodos() {
        showLoading(true);

        RetrofitClient.getClient().getTodos().enqueue(new Callback<TodoResponse>() {
            @Override
            public void onResponse(Call<TodoResponse> call, Response<TodoResponse> response) {
                showLoading(false);

                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().isStatus()) {
                        todoList.clear();
                        todoList.addAll(response.body().getData());
                        adapter.updateList(todoList);
                    } else {
                        Toast.makeText(MainActivity.this, "Failed to load todos", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(MainActivity.this, "Response error", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<TodoResponse> call, Throwable t) {
                showLoading(false);
                Toast.makeText(MainActivity.this, "Network error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void addTodo() {
        String title = editTextTodo.getText().toString().trim();

        if (title.isEmpty()) {
            Toast.makeText(this, "Please enter todo title", Toast.LENGTH_SHORT).show();
            return;
        }

        showLoading(true);
        TodoRequest request = new TodoRequest(title);

        RetrofitClient.getClient().addTodo(request).enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                showLoading(false);

                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().isStatus()) {
                        Toast.makeText(MainActivity.this, "Todo added successfully", Toast.LENGTH_SHORT).show();
                        editTextTodo.setText("");
                        loadTodos(); // Reload data
                    } else {
                        Toast.makeText(MainActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                showLoading(false);
                Toast.makeText(MainActivity.this, "Failed to add todo", Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void showEditDialog(Todo todo) {
        AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(this);
        LayoutInflater inflater = this.getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_edit_todo, null);
        dialogBuilder.setView(dialogView);

        EditText editText = dialogView.findViewById(R.id.editTextDialog);
        editText.setText(todo.getTitle());

        dialogBuilder.setTitle("Edit Todo");
        dialogBuilder.setPositiveButton("Update", (dialog, which) -> {
            String newTitle = editText.getText().toString().trim();
            if (!newTitle.isEmpty()) {
                updateTodo(todo.getId(), newTitle);
            }
        });

        dialogBuilder.setNegativeButton("Cancel", null);

        AlertDialog alertDialog = dialogBuilder.create();
        alertDialog.show();
    }

    private void updateTodo(int id, String newTitle) {
        showLoading(true);
        TodoRequest request = new TodoRequest(id, newTitle);

        RetrofitClient.getClient().updateTodo(request).enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                showLoading(false);

                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().isStatus()) {
                        Toast.makeText(MainActivity.this, "Todo updated successfully", Toast.LENGTH_SHORT).show();
                        loadTodos(); // Reload data
                    } else {
                        Toast.makeText(MainActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                showLoading(false);
                Toast.makeText(MainActivity.this, "Failed to update todo", Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void deleteTodo(int id, int position) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Todo")
                .setMessage("Are you sure you want to delete this todo?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    performDelete(id, position);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void performDelete(int id, int position) {
        showLoading(true);
        TodoRequest request = new TodoRequest(id, "");

        RetrofitClient.getClient().deleteTodo(request).enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                showLoading(false);

                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().isStatus()) {
                        Toast.makeText(MainActivity.this, "Todo deleted successfully", Toast.LENGTH_SHORT).show();
                        adapter.removeItem(position);
                    } else {
                        Toast.makeText(MainActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                showLoading(false);
                Toast.makeText(MainActivity.this, "Failed to delete todo", Toast.LENGTH_SHORT).show();
            }
        });
    }
}