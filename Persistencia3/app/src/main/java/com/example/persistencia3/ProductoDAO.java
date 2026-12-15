package com.example.persistencia3;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class ProductoDAO {

    private final DBHelper dbHelper;

    public ProductoDAO(Context context){
        this.dbHelper = DBHelper.getInstance(context);
    }

    //Metodo que devuelve el objeto completo a traves del nombre
    public Producto obtenerProductoPorNombre(String nombre){
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        try(Cursor cursor = db.query(AppContract.ProductoEntry.TABLE_NAME_PRODUCTO,null, AppContract.ProductoEntry.COLUMN_NAME_PRODUCTO + "=?",
                new String[]{nombre}, null, null, null)){
            if(cursor != null && cursor.moveToFirst()){
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(AppContract.ProductoEntry.COLUMN_ID_PRODUCTO));
                String nombreProducto = cursor.getString(cursor.getColumnIndexOrThrow(AppContract.ProductoEntry.COLUMN_NAME_PRODUCTO));
                String imagen = cursor.getString(cursor.getColumnIndexOrThrow(AppContract.ProductoEntry.COLUMN_IMAGEN_PRODUCTO));
                return new Producto(id, nombreProducto, imagen);
            }
        }
        return null;
    }

    //Actualizar el producto en BBDD
    public int actualizar(Producto producto){
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(AppContract.ProductoEntry.COLUMN_ID_PRODUCTO, producto.getId());
        cv.put(AppContract.ProductoEntry.COLUMN_NAME_PRODUCTO, producto.getNombre());
        cv.put(AppContract.ProductoEntry.COLUMN_IMAGEN_PRODUCTO, producto.getImagen());

        //Estructura de la consulta SQL
        String where = AppContract.ProductoEntry.COLUMN_ID_PRODUCTO + "=?";
        String[] valoresWhere = {String.valueOf(producto.getId())};

        int filas = db.update(AppContract.ProductoEntry.TABLE_NAME_PRODUCTO, cv, where, valoresWhere);

        return filas;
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
