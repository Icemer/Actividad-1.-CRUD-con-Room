package com.example.actividad1crudconroom;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView rvTasks;
    TaskAdapter adapter;
    AppDatabase db;
    FloatingActionButton btnAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_activity);

        rvTasks = findViewById(R.id.rvTasks);
        rvTasks.setLayoutManager(new LinearLayoutManager(this));

        btnAdd = findViewById(R.id.btnAdd);

        db = AppDatabase.getInstance(this);

        List<Task> lista = db.taskDao().getTasks();
        adapter = new TaskAdapter(lista);
        rvTasks.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SaveTask.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        List<Task> nuevaLista = db.taskDao().getTasks();
        adapter = new TaskAdapter(nuevaLista);
        rvTasks.setAdapter(adapter);
    }
}
