package com.example.actividad1crudconroom;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;


public class EditTask extends AppCompatActivity {

    EditText etTitle, etDescription;
    int taskId;
    CheckBox cbIsCompleted;
    Button btnSave, btnDelete;

    AppDatabase db;
    Task task;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.edit_task);

        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        cbIsCompleted = findViewById(R.id.cbIsCompleted);
        btnSave = findViewById(R.id.btnSave);
        btnDelete = findViewById(R.id.btnDelete);

        db = AppDatabase.getInstance(this);

        taskId = getIntent().getIntExtra("taskId", -1);

        if (taskId == -1) {
            Toast.makeText(this, "Error: No se encontró la tarea", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        task = db.taskDao().getById(taskId);

        etTitle.setText(task.getTaskTitle());
        etDescription.setText(task.getTaskDescription());
        cbIsCompleted.setChecked(task.isCompleted());

        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText().toString();
            String description = etDescription.getText().toString();
            boolean completed = cbIsCompleted.isChecked();

            if (title.isEmpty()) {
                Toast.makeText(this, "El título es obligatorio", Toast.LENGTH_SHORT).show();
                return;
            }

            task.setTaskTitle(title);
            task.setTaskDescription(description);
            task.setCompleted(completed);

            db.taskDao().update(task);

            Toast.makeText(this, "Guardado!", Toast.LENGTH_SHORT).show();
            finish();
        });

        btnDelete.setOnClickListener(v -> {
            db.taskDao().delete(task);
            Toast.makeText(this, "Tarea eliminada", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}