package com.example.spinnerviewpersonalizado.dao;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.spinnerviewpersonalizado.bbdd.AppContract;
import com.example.spinnerviewpersonalizado.bbdd.DBHelper;
import com.example.spinnerviewpersonalizado.modelos.Usuario;

public class UsuarioDAO {
    private final DBHelper dbHelper;

    public UsuarioDAO(Context context) {
        this.dbHelper = DBHelper.getInstance(context);
    }

    public Usuario obtenerPorNombre(String nombre){
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        try (Cursor cursor = db.query(AppContract.UsuarioEntry.TABLE_NAME, null,
                AppContract.UsuarioEntry.COLUMN_NAME + " = ?", new String[]{nombre},
                null, null, null)) {

            if (cursor != null && cursor.moveToFirst()) {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(AppContract.UsuarioEntry.COLUMN_ID));
                String nombreUsuario = cursor.getString(cursor.getColumnIndexOrThrow(AppContract.UsuarioEntry.COLUMN_NAME));
                String contrasena = cursor.getString(cursor.getColumnIndexOrThrow(AppContract.UsuarioEntry.COLUMN_PASSWORD));
                byte[] logo = cursor.getBlob(cursor.getColumnIndexOrThrow(AppContract.UsuarioEntry.COLUMN_LOGO));
                return new Usuario(id, nombreUsuario, contrasena, logo);
            }
        }
        return null;
    }
}
