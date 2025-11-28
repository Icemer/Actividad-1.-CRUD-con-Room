package com.example.actividad1crudconroom.view;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.actividad1crudconroom.R;
import com.example.actividad1crudconroom.controller.TaskController;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class SaveTask extends AppCompatActivity {

    EditText etTitle, etDescription;
    Button btnSave;

    TaskController controller;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.save_task);

        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        btnSave = findViewById(R.id.btnSave);

        controller = new TaskController(this);

        btnSave.setOnClickListener(v -> {
            String taskTitle = etTitle.getText().toString();
            String taskDescription = etDescription.getText().toString();
            String createdAt = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(new Date());

            if (taskTitle.isEmpty()) {
                Toast.makeText(this, "El título no puede estar vacío", Toast.LENGTH_SHORT).show();
                return;
            }
            if (createdAt.isEmpty()) {
                Toast.makeText(this, "Error inesperado: fecha inválida", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean success = controller.addTask(taskTitle, taskDescription,createdAt,false);

            if (success) {
                Toast.makeText(this, "Guardado!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Error al guardar", Toast.LENGTH_SHORT).show();
            }
        });
    }
}