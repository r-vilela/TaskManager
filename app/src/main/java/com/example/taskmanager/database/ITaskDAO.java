package com.example.taskmanager.database;

import android.content.ContentValues;

import java.util.List;

public interface ITaskDAO {
    public ContentValues pesquisarPorId(int id);
    public List<ContentValues> pesquisarPorTodos();
    public long inserir(ContentValues cv);
    public void alterarRegistro(int id, String task);
    public void deletarRegistro(int id);
}
