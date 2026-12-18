package com.example.spinnerviewpersonalizado.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.spinnerviewpersonalizado.bbdd.AppContract;
import com.example.spinnerviewpersonalizado.bbdd.DBHelper;
import com.example.spinnerviewpersonalizado.modelos.Producto;

import java.util.ArrayList;
import java.util.List;


public class ProductoDAO {

    private final DBHelper dbHelper;

    public ProductoDAO(Context context) {
        this.dbHelper = DBHelper.getInstance(context);
    }

    public long insertarProducto(Producto producto, int idUser){
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(AppContract.ProductoEntry.COLUMN_NAME, producto.getNombre());
        cv.put(AppContract.ProductoEntry.COLUMN_DESCRIPCION, producto.getDescripcion());
        cv.put(AppContract.ProductoEntry.COLUMN_PRECIO, producto.getPrecio());
        cv.put(AppContract.ProductoEntry.COLUMN_USUARIO_ID, idUser);
        cv.put(AppContract.ProductoEntry.COLUMN_IMAGEN_ID, producto.getImagenId());
        return db.insert(AppContract.ProductoEntry.TABLE_NAME, null, cv);
    }

    public List<Producto> obtenerProductos(int idUser){
        List<Producto>listaProducto = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        try (Cursor cursor = db.query(AppContract.ProductoEntry.TABLE_NAME, null,
                AppContract.ProductoEntry.COLUMN_USUARIO_ID + " = 0 OR " + AppContract.ProductoEntry.COLUMN_USUARIO_ID
                        + " = ?", new String[]{String.valueOf(idUser)}, null, null, null)) {

            while (cursor != null && cursor.moveToNext()) {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(AppContract.ProductoEntry.COLUMN_ID));
                String nombre = cursor.getString(cursor.getColumnIndexOrThrow(AppContract.ProductoEntry.COLUMN_NAME));
                String descripcion = cursor.getString(cursor.getColumnIndexOrThrow(AppContract.ProductoEntry.COLUMN_DESCRIPCION));
                double precio = cursor.getDouble(cursor.getColumnIndexOrThrow(AppContract.ProductoEntry.COLUMN_PRECIO));
                String ruta = cursor.getString(cursor.getColumnIndexOrThrow(AppContract.ProductoEntry.COLUMN_RUTA));
                int usuario = cursor.getInt(cursor.getColumnIndexOrThrow(AppContract.ProductoEntry.COLUMN_USUARIO_ID));
                int imagenId = cursor.getInt(cursor.getColumnIndexOrThrow(AppContract.ProductoEntry.COLUMN_IMAGEN_ID));

                listaProducto.add(new Producto(id, nombre, descripcion, precio, ruta, usuario, imagenId));
            }
        }
        return  listaProducto;
    }
}
