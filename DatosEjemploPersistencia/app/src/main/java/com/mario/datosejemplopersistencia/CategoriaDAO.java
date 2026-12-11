package com.mario.datosejemplopersistencia;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class CategoriaDAO {

    private final DBHelper dbHelper;

    public CategoriaDAO(Context context) {
        this.dbHelper=DBHelper.getInstance(context);
    }

    //insertar nuevos usuarios, validar en main si el metodo devuelve -1 (error)
    public long insertar(Categoria cat){
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(AppContract.CategoriaEntry.COLUMN_NAME, cat.getNombre());

        return db.insert(AppContract.CategoriaEntry.TABLE_NAME, null, cv);
    }

    // Metodo para comprobar si la categoria existe o tiene que generarla nueva
    public long obtenerID (String nombre) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        String [] colums = {AppContract.CategoriaEntry.COLUMN_ID};

        try (Cursor cursor = db.query(AppContract.CategoriaEntry.TABLE_NAME, colums,
                AppContract.CategoriaEntry.COLUMN_NAME+" = ?",new String []{nombre}, null, null, null)) {
            if (cursor != null && cursor.moveToFirst()){
                return cursor.getLong(cursor.getColumnIndexOrThrow(AppContract.CategoriaEntry.COLUMN_ID));
            }
        }

        return insertar(new Categoria(nombre));
    }




}
