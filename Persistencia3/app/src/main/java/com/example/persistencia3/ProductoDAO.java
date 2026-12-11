package com.example.persistencia3;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class ProductoDAO {

    private final DBHelper dbHelper;

    public ProductoDAO(Context context){
        this.dbHelper = DBHelper.getInstance(context);
    }

    //obtener imagen por nombre
    public String obtenerImagenNombre(String nombre){

        SQLiteDatabase db = dbHelper.getReadableDatabase();

        String [] columnas = {AppContract.ProductoEntry.COLUMN_IMAGEN_PRODUCTO};
        String campos = AppContract.ProductoEntry.COLUMN_NAME_PRODUCTO + " = ?";
        String[] valores = {nombre};


        try(Cursor cursor = db.query(AppContract.ProductoEntry.TABLE_NAME_PRODUCTO, columnas, campos, valores, null, null, null)){
            if(cursor != null && cursor.moveToFirst()){

                String ruta = cursor.getString(cursor.getColumnIndexOrThrow(AppContract.ProductoEntry.COLUMN_IMAGEN_PRODUCTO));
                return ruta;
            }
            return null;
        }
    }

}
