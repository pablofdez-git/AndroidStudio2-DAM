package com.example.ejemplopersistencia2;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;

import java.io.ByteArrayOutputStream;

public class ProductoDAO {

    private final DBHelper dbHelper;

    public ProductoDAO(Context context) {
        this.dbHelper = DBHelper.getInstance(context);
    }
    //Inserta un producto completo (convirtiendo Bitmap a BLOB si tiene imagen)
    // se deben guardar en /storage/emulated/0/Pictures para que salgan en la galeria
    public long insertar(Producto producto){
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(AppContract.ProductoEntry.COLUMN_NAME, producto.getNombre());
        cv.put(AppContract.ProductoEntry.COLUMN_PRECIO, producto.getPrecio());
        cv.put(AppContract.ProductoEntry.COLUMN_CATEGORIA_ID, producto.getCategoria().getId());

        if(producto.getImagen() != null){
            // Crea un flujo de salida en memoria (RAM) que actuara como contenedor temporal
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            // Toma el Bitmap del producto y lo codifica en formato png
            producto.getImagen().compress(Bitmap.CompressFormat.PNG, 100, stream);
            //Convierte el contenido del 'stream' a bytes (byte[]) y lo añade al ContentValues
            // asociado a la columna de la imagen (tipo BLOB)
            cv.put(AppContract.ProductoEntry.COLUMN_IMAGEN, stream.toByteArray());
        }
        return db.insert(AppContract.ProductoEntry.TABLE_NAME, null, cv);

    }

}
