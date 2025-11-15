package com.example.taskmanager.ui;

import android.content.ContentValues;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.taskmanager.R;
import com.example.taskmanager.database.TaskDAO;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.textfield.TextInputEditText;

public class AddTaskActivity extends AppCompatActivity {

    private TextInputEditText txtTask;
    private Button btnAdd;
    private MaterialToolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_task);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtTask = findViewById(R.id.txtTask);
        btnAdd = findViewById(R.id.btnAdd);
        toolbar = findViewById(R.id.toolbar);

        Intent intent = getIntent();
        int id = intent.getIntExtra("id", 0);

        if(id!=0){
            toolbar.setTitle("Update Task");
            txtTask.setText(intent.getStringExtra("task"));
        }

        btnAdd.setOnClickListener(view -> {
            String task = txtTask.getText().toString();
            if(!task.isEmpty()){
                TaskDAO dao = new TaskDAO(this);
                if(id==0){
                    ContentValues cv = new ContentValues();
                    cv.put("task", task);
                    dao.inserir(cv);
                    Toast.makeText(AddTaskActivity.this, "Task " + task + " added!", Toast.LENGTH_SHORT).show();
                }else{
                    dao.alterarRegistro(id,task);
                    Toast.makeText(AddTaskActivity.this, "Task " + task + " updated!", Toast.LENGTH_SHORT).show();
                }
                Intent nIntent = new Intent(AddTaskActivity.this, MainActivity.class);
                startActivity(nIntent);
            }
        });
    }
}