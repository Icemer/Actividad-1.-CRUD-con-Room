package com.example.actividad1crudconroom.view;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;

import com.example.actividad1crudconroom.R;
import com.example.actividad1crudconroom.controller.TaskController;
import com.example.actividad1crudconroom.model.Task;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView rvTasks;
    TaskAdapter adapter;
    TaskController controller;
    FloatingActionButton btnAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_activity);

        rvTasks = findViewById(R.id.rvTasks);
        rvTasks.setLayoutManager(new LinearLayoutManager(this));

        btnAdd = findViewById(R.id.btnAdd);

        controller = new TaskController(this);

        List<Task> lista = controller.getAllTasks();
        adapter = new TaskAdapter(this, lista, controller);
        rvTasks.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SaveTask.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        List<Task> nuevaLista = controller.getAllTasks();
        adapter = new TaskAdapter(this, nuevaLista, controller);
        rvTasks.setAdapter(adapter);
    }
}
