package com.example.actividad1crudconroom.view;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import com.example.actividad1crudconroom.R;
import com.example.actividad1crudconroom.controller.TaskController;
import com.example.actividad1crudconroom.model.Task;


public class EditTask extends AppCompatActivity {

    EditText etTitle, etDescription;
    CheckBox cbIsCompleted;
    Button btnSave, btnDelete;

    TaskController controller;
    Task task;
    int taskId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.edit_task);

        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        cbIsCompleted = findViewById(R.id.cbIsCompleted);
        btnSave = findViewById(R.id.btnSave);
        btnDelete = findViewById(R.id.btnDelete);

        controller = new TaskController(this);

        taskId = getIntent().getIntExtra("taskId", -1);

        if (taskId == -1) {
            Toast.makeText(this, "Error: No se encontró la tarea", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        task = controller.getTaskById(taskId);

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

            controller.updateTask(task);

            Toast.makeText(this, "Guardado!", Toast.LENGTH_SHORT).show();
            finish();
        });

        btnDelete.setOnClickListener(v -> {
            controller.deleteTask(task);
            Toast.makeText(this, "Tarea eliminada", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}