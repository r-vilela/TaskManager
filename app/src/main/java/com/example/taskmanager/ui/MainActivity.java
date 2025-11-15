package com.example.taskmanager.ui;

import android.content.ContentValues;
import android.content.Intent;
import android.os.Bundle;

import com.example.taskmanager.R;
import com.example.taskmanager.database.TaskDAO;
import com.example.taskmanager.utils.Adapter;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.navigation.ui.AppBarConfiguration;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.taskmanager.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private AppBarConfiguration appBarConfiguration;
    private ActivityMainBinding binding;
    private Adapter adapter;
    private List<ContentValues> list;
    private RecyclerView recycleView;
    private TaskDAO taskDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);

        list = new ArrayList<>();
        adapter = new Adapter(list);
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
        taskDAO = new TaskDAO(this);

        recycleView  = findViewById(R.id.recycleView);

        recycleView.setLayoutManager(layoutManager);
        recycleView.setHasFixedSize(true);
        recycleView.addItemDecoration(new DividerItemDecoration(getApplicationContext(), LinearLayout.VERTICAL));
        recycleView.setAdapter(adapter);

        List<ContentValues> resultado;

        resultado = taskDAO.pesquisarPorTodos();

        if(!resultado.isEmpty()){
            list.clear();
            list.addAll(resultado);
            adapter.notifyDataSetChanged();
        }


        binding.fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, AddTaskActivity.class);
                startActivity(intent);
            }
        });

        adapter.setOnItemClickListener(new Adapter.OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                Intent intent = new Intent(MainActivity.this, AddTaskActivity.class);
                System.out.println("On Item Click " + list.get(position).getAsString("id"));
                intent.putExtra("id", Integer.parseInt(list.get(position).getAsString("id")));
                intent.putExtra("task", list.get(position).getAsString("task"));
                startActivity(intent);
            }

            @Override
            public void onItemLongClick(int position) {
                Toast.makeText(MainActivity.this, "Task removed: " + list.get(position).getAsString("task"), Toast.LENGTH_SHORT).show();
                list.remove(position);
                taskDAO.deletarRegistro(list.get(position).getAsInteger("id"));
                adapter.notifyDataSetChanged();
            }
        });
    }
}