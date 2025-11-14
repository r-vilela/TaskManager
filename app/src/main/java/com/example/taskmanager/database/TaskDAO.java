package com.example.taskmanager.database;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TaskDAO implements ITaskDAO{

    private SQLiteDatabase leitura;
    private SQLiteDatabase escrita;
    private DbHelper dbHelper;

    public TaskDAO(Context context){
        dbHelper = new DbHelper(context);
        this.leitura = dbHelper.getReadableDatabase();
        this.escrita = dbHelper.getWritableDatabase();
    }
    @SuppressLint("Range")
    public List<ContentValues> pesquisar(String sql, String where[]) {
        List<ContentValues>lista = new ArrayList<ContentValues>();
        Cursor cursor = this.leitura.rawQuery(sql, where);

        if(cursor.moveToFirst()){
            do{
                ContentValues cv = new ContentValues();
                cv.put("id", cursor.getInt(cursor.getColumnIndex("id")));
                cv.put("task", cursor.getString(cursor.getColumnIndex("task")));
                lista.add(cv);
            }while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }

    @SuppressLint("Range")
    @Override
    public ContentValues pesquisarPorId(int id) {
        ContentValues cv = new ContentValues();
        String sql = "Select * FROM tasks WHERE id = ?";
        String where [] = new String[]{String.valueOf(id)};
        Cursor cursor = this.leitura.rawQuery(sql,where);
        if(cursor.moveToFirst()){
            cv.put("id", cursor.getInt(cursor.getColumnIndex("id")));
            cv.put("task", cursor.getString(cursor.getColumnIndex("task")));
        }
        cursor.close();

        return cv;
    }

    @Override
    public List<ContentValues> pesquisarPorTodos() {
        String sql = "SELECT * FROM tasks ORDER BY id";
        String where[] = null;
        return pesquisar(sql, where);
    }

    @Override
    public long inserir(ContentValues cv) {
        long id =this.escrita.insert("tasks", null, cv);
        return id;
    }

    @Override
    public void alterarRegistro(int id, String task) {
        ContentValues valores = new ContentValues();
        String where = "id=?";
        String[] whereArgs = new String[]{String.valueOf(id)};
        valores.put("task", task);
        this.escrita.update("tasks", valores, where, whereArgs);
    }

    @Override
    public void deletarRegistro(int id) {
        String where = "id=?";
        String[] whereArgs = new String[]{String.valueOf(id)};
        this.escrita.delete("tasks", where, whereArgs);
    }
}
