package com.example.taskmanagerapp;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TaskViewModel extends AndroidViewModel {

    private TaskDao taskDao;
    private TaskDatabase db;
    private LiveData<List<Task>> allTasks;
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();

    public TaskViewModel(@NonNull Application application) {
        super(application);
        // Room Database instance
        db = TaskDatabase.getInstance(application);
        taskDao = db.taskDao();
        // Load all tasks from DB
        allTasks = taskDao.getAllTasks();
    }

    // Getter for all tasks
    public LiveData<List<Task>> getAllTasks() {
        return allTasks;
    }

    // Insert new task
    public void insert(Task task) {
        executorService.execute(() -> taskDao.insert(task));
    }

    // Update existing task
    public void update(Task task) {
        executorService.execute(() -> taskDao.update(task));
    }

    // Delete a task
    public void delete(Task task) {
        executorService.execute(() -> taskDao.delete(task));
    }
}
