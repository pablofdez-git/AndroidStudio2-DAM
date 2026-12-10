package com.example.ejemplopersistencia;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
    private final DBHelper dbHelper;
    public UsuarioDAO(Context context){
        //recuperamos la unica instancia que existe de la base de datos
        this.dbHelper = DBHelper.getInstance(context);
    }

    /**
     * Metodo de tipo long para insertar nuevos usuarios
     * @param usuario
     * @return
     */
    public long insertar(Usuario usuario){
        //hay que validar que la base de datos esta activa para poder escribir
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(UsuarioContract.COLUMN_NAME, usuario.getNombre());
        //long id = db.insert(UsuarioContract.TABLE_NAME, null,values);
        return db.insert(UsuarioContract.TABLE_NAME, null,values);
    }

    /**
     * Metodo de tipo void para borrar usuarios
     * @param usuario
     */
    public void borrar(Usuario usuario){
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete(UsuarioContract.TABLE_NAME, UsuarioContract.COLUMN_ID+"=?", new String[]{String.valueOf(usuario.getId())});

    }

    //
    /**
     * Metodo para consultar todos los usuarios que hay en la tabla
     */
    public List<Usuario> obtenerTodos(){
        List<Usuario> lista = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        try(Cursor cursor = db.query(UsuarioContract.TABLE_NAME, null, null, null, null, null, null)){
            while(cursor != null && cursor.moveToNext()){
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(UsuarioContract.COLUMN_ID));
                String nombre = cursor.getString(cursor.getColumnIndexOrThrow(UsuarioContract.COLUMN_NAME));

                lista.add(new Usuario(id, nombre));
            }
        }

        return lista;
    }

}
