package com.example.taskmanagerapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

    private EditText editTextTitle;
    private EditText editTextDescription;
    private Button buttonAdd;

    private TaskViewModel taskViewModel;
    private TaskAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1️⃣ UI Components Initialization
        editTextTitle = findViewById(R.id.edit_text_title);
        editTextDescription = findViewById(R.id.edit_text_description);
        buttonAdd = findViewById(R.id.button_add);

        // 2️⃣ RecyclerView Setup
        RecyclerView recyclerView = findViewById(R.id.recycler_view_tasks);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);

        adapter = new TaskAdapter();
        recyclerView.setAdapter(adapter);

        // 3️⃣ ViewModel Initialization
        taskViewModel = new ViewModelProvider(this).get(TaskViewModel.class);

        // 4️⃣ Observe LiveData from Room Database
        taskViewModel.getAllTasks().observe(this, tasks -> adapter.setTasks(tasks));

        // 5️⃣ Add Button Click
        buttonAdd.setOnClickListener(v -> addTask());

        // 6️⃣ Adapter Click Events
        adapter.setOnItemClickListener(new TaskAdapter.OnItemClickListener() {
            @Override
            public void onDeleteClick(Task task) {
                taskViewModel.delete(task);
                Toast.makeText(MainActivity.this, "Task deleted", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onCheckClick(Task task, boolean isChecked) {
                task.setCompleted(isChecked);
                taskViewModel.update(task);
            }

            @Override
            public void onEditClick(Task task) {
                showEditDialog(task);
            }
        });
    }

    // 7️⃣ Add Task Method
    private void addTask() {
        String title = editTextTitle.getText().toString().trim();
        String description = editTextDescription.getText().toString().trim();

        if (TextUtils.isEmpty(title)) {
            Toast.makeText(this, "Please enter a title", Toast.LENGTH_SHORT).show();
            return;
        }

        Task task = new Task(title, description, false);
        taskViewModel.insert(task);

        editTextTitle.setText("");
        editTextDescription.setText("");
        Toast.makeText(this, "Task added", Toast.LENGTH_SHORT).show();
    }

    // 8️⃣ Edit/Update Task Method
    private void showEditDialog(Task task) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Edit Task");

        // Create EditTexts programmatically
        final EditText editTitle = new EditText(this);
        editTitle.setText(task.getTitle());
        final EditText editDescription = new EditText(this);
        editDescription.setText(task.getDescription());

        // LinearLayout to hold EditTexts
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 40, 50, 10);
        layout.addView(editTitle);
        layout.addView(editDescription);

        builder.setView(layout);

        builder.setPositiveButton("Update", (dialog, which) -> {
            String newTitle = editTitle.getText().toString().trim();
            String newDescription = editDescription.getText().toString().trim();

            if (TextUtils.isEmpty(newTitle)) {
                Toast.makeText(this, "Title cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            task.setTitle(newTitle);
            task.setDescription(newDescription);
            taskViewModel.update(task);
            Toast.makeText(this, "Task updated", Toast.LENGTH_SHORT).show();
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());

        builder.create().show();
    }
}
