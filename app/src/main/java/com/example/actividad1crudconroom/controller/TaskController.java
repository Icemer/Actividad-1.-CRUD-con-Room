package com.example.actividad1crudconroom.controller;

import android.content.Context;
import android.util.Log;

import com.example.actividad1crudconroom.model.TaskDatabase;
import com.example.actividad1crudconroom.model.Task;
import com.example.actividad1crudconroom.model.TaskDao;

import java.util.List;

public class TaskController {

    private final TaskDao taskDao;

    public TaskController(Context context) {
        TaskDatabase database = TaskDatabase.getInstance(context);
        taskDao = database.taskDao();
    }

    public boolean addTask(String title, String description, String createdAt, boolean completed) {
        try {
            Task task = new Task(title, description, createdAt, completed);
            taskDao.insert(task);
            Log.i("TASK_SAVE", "La tarea se almacenó correctamente");
            return true;

        } catch (Exception e) {
            Log.e("TASK_ERROR", e.getMessage());
            return false;
        }
    }

    public List<Task> getAllTasks() {
        return taskDao.getTasks();
    }

    public Task getTaskById(int id) {
        return taskDao.getById(id);
    }

    public boolean updateTask(Task task) {
        try {
            taskDao.update(task);
            Log.i("TASK_UPDATE", "La tarea se actualizó correctamente");
            return true;

        } catch (Exception e) {
            Log.e("TASK_UPDATE_ERROR", e.getMessage());
            return false;
        }
    }

    public boolean deleteTask(Task task) {
        try {
            taskDao.delete(task);
            Log.i("TASK_DELETE", "La tarea se eliminó correctamente");
            return true;

        } catch (Exception e) {
            Log.e("TASK_DELETE_ERROR", e.getMessage());
            return false;
        }
    }
}
