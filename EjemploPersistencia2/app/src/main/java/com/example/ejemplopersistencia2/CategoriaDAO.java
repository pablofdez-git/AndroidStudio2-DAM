package com.example.ejemplopersistencia2;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

public class CategoriaDAO {
    private final DBHelper dbHelper;

    public CategoriaDAO(Context context) {
        this.dbHelper = DBHelper.getInstance(context);
    }

    public long insertar(Categoria categoria){
        //validar que la base de  datos esta activa para poder escribir
        SQLiteDatabase db =dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(AppContract.CategoriaEntry.COLUMN_NAME, categoria.getNombre());
        return db.insert(AppContract.CategoriaEntry.TABLE_NAME, null, values);
    }

}
