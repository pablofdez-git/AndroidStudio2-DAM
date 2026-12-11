package com.mario.datosejemplopersistencia;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import java.io.ByteArrayOutputStream;

public class ProductoDAO {

    private final DBHelper dbHelper;
    public ProductoDAO(Context context) {
        this.dbHelper=DBHelper.getInstance(context);
    }

    public long insertar(Producto prod){
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(AppContract.ProductoEntry.COLUMN_NAME_PRODUCTO, prod.getNombre());
        cv.put(AppContract.ProductoEntry.COLUMN_PRECIO_PRODUCTO, prod.getPrecio());
        cv.put(AppContract.ProductoEntry.COLUMN_CATEGORIA_PRODUCTO, prod.getCategoriaID());

        if (prod.getImagen() != null) {
            // Crea un flujo de salida en memoria (RAM) que actuará como contenedor temporal
            ByteArrayOutputStream stream = new ByteArrayOutputStream();

            // Toma el Bitmap del producto y lo codifica en formato PNG
            prod.getImagen().compress(Bitmap.CompressFormat.PNG, 100, stream);

            // Convierte el contenido del 'stream' a bytes (byte[]) y lo añade ak ContentValues
            //      asociado a la columna de la imagen (tipo BLOB)
            cv.put(AppContract.ProductoEntry.COLUMN_IMAGEN_PRODUCTO, stream.toByteArray());
        }

        return db.insert(AppContract.ProductoEntry.TABLE_NAME_PRODUCTO, null, cv);
    }

    // Recupera la imagen de un producto buscando por nombre
    public Bitmap obtenerImagen (String nombre){
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        String [] columnas = {AppContract.ProductoEntry.COLUMN_IMAGEN_PRODUCTO};
        Bitmap bitmap = null;

        try (Cursor cursor = db.query(AppContract.ProductoEntry.TABLE_NAME_PRODUCTO, columnas,
                AppContract.ProductoEntry.COLUMN_NAME_PRODUCTO + " = ?", new String[]{nombre}, null, null, null)){
            if (cursor != null && cursor.moveToFirst()){
                int idImg = cursor.getColumnIndexOrThrow(AppContract.ProductoEntry.COLUMN_IMAGEN_PRODUCTO);

                byte [] bytes = cursor.getBlob(idImg);

                bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);


            }
        }

        return bitmap;
    }



}
