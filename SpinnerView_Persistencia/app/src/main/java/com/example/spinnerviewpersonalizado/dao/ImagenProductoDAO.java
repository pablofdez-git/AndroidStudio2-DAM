package com.example.spinnerviewpersonalizado.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.spinnerviewpersonalizado.bbdd.AppContract;
import com.example.spinnerviewpersonalizado.bbdd.DBHelper;

public class ImagenProductoDAO {

    private final DBHelper dbHelper;

    public ImagenProductoDAO(Context context) {
        this.dbHelper = DBHelper.getInstance(context);
    }

    public long insertarimagen(byte[] imagen){
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(AppContract.ImagenProductoEntry.COLUMN_IMAGEN, imagen);
        return db.insert(AppContract.ImagenProductoEntry.TABLE_NAME, null, cv);
    }

    public byte[] obtenerPorId(int id){
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        try (Cursor cursor = db.query(AppContract.ImagenProductoEntry.TABLE_NAME, new String[]{AppContract.ImagenProductoEntry.COLUMN_IMAGEN},
                AppContract.ImagenProductoEntry.COLUMN_ID + " = ?", new String[]{String.valueOf(id)}, null, null, null)) {

            if(cursor != null && cursor.moveToFirst()){
                return cursor.getBlob(cursor.getColumnIndexOrThrow(AppContract.ImagenProductoEntry.COLUMN_IMAGEN));
            }

        }
        return null;
    }

}
