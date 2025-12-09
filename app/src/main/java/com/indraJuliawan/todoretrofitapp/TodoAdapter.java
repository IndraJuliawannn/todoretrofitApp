package com.indraJuliawan.todoretrofitapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TodoAdapter extends RecyclerView.Adapter<TodoAdapter.ViewHolder> {
    private List<Todo> todoList;
    private MainActivity activity;

    public TodoAdapter(List<Todo> todoList, MainActivity activity) {
        this.todoList = todoList;
        this.activity = activity;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_todo, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Todo todo = todoList.get(position);

        holder.textViewTitle.setText(todo.getTitle());
        holder.textViewDate.setText(todo.getCreatedAt());

        // Edit button click
        holder.buttonEdit.setOnClickListener(v -> {
            activity.showEditDialog(todo);
        });

        // Delete button click
        holder.buttonDelete.setOnClickListener(v -> {
            activity.deleteTodo(todo.getId(), position);
        });
    }

    @Override
    public int getItemCount() {
        return todoList.size();
    }

    public void updateList(List<Todo> newList) {
        todoList = newList;
        notifyDataSetChanged();
    }

    public void removeItem(int position) {
        todoList.remove(position);
        notifyItemRemoved(position);
    }

    public void addItem(Todo todo) {
        todoList.add(0, todo);
        notifyItemInserted(0);
    }

    public void updateItem(Todo todo, int position) {
        todoList.set(position, todo);
        notifyItemChanged(position);
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textViewTitle, textViewDate;
        ImageButton buttonEdit, buttonDelete;

        ViewHolder(View itemView) {
            super(itemView);
            textViewTitle = itemView.findViewById(R.id.textViewTitle);
            textViewDate = itemView.findViewById(R.id.textViewDate);
            buttonEdit = itemView.findViewById(R.id.buttonEdit);
            buttonDelete = itemView.findViewById(R.id.buttonDelete);
        }
    }


}
