package com.example.actividad1crudconroom;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class SaveTask extends AppCompatActivity {

    EditText etTitle, etDescription;
    Button btnSave;

    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.save_task);

        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        btnSave = findViewById(R.id.btnSave);

        db = AppDatabase.getInstance(this);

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

            Task task = new Task(taskTitle,taskDescription,createdAt,false);

            db.taskDao().insert(task);

            Toast.makeText(this, "Guardado!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}