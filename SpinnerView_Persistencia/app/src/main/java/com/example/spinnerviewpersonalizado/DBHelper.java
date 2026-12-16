package com.example.spinnerviewpersonalizado;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import androidx.annotation.Nullable;

import java.io.ByteArrayOutputStream;
import java.net.ConnectException;

public class DBHelper extends SQLiteOpenHelper {

    private static DBHelper instancia;
    private Context context;

    private DBHelper(Context context) {
        super(context.getApplicationContext(), AppContract.NAME_DATABASE, null, AppContract.VERSION_DATABASE);
        this.context = context.getApplicationContext();
    }
    public static synchronized DBHelper getInstance(Context context){
        if(instancia == null){
            instancia = new DBHelper(context);
        }
        return instancia;
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    /**
     * Se usa ContentValues en vez de exeSQL porque el logo es un array de bytes y no se puede escribir dentro de una sentencia SQL en texto
     * @param db The database.
     */
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(AppContract.UsuarioEntry.TABLE_CREATE);
        db.execSQL(AppContract.ImagenProductoEntry.TABLE_CREATE);
        db.execSQL(AppContract.ProductoEntry.TABLE_CREATE);

        //admin
        ContentValues admin = new ContentValues();
        admin.put(AppContract.UsuarioEntry.COLUMN_NAME, "admin");
        admin.put(AppContract.UsuarioEntry.COLUMN_PASSWORD, "admin");
        admin.put(AppContract.UsuarioEntry.COLUMN_LOGO, drawableABytes(R.drawable.logo_admin));
        db.insert(AppContract.UsuarioEntry.TABLE_NAME, null, admin);

        //user
        ContentValues user = new ContentValues();
        user.put(AppContract.UsuarioEntry.COLUMN_NAME, "user");
        user.put(AppContract.UsuarioEntry.COLUMN_PASSWORD, "1234");
        user.put(AppContract.UsuarioEntry.COLUMN_LOGO, drawableABytes(R.drawable.logo_registrado));
        db.insert(AppContract.UsuarioEntry.TABLE_NAME, null, user);

        //productos
        String insertProducto = "INSERT INTO " + AppContract.ProductoEntry.TABLE_NAME + " ("
                + AppContract.ProductoEntry.COLUMN_NAME + ", "
                + AppContract.ProductoEntry.COLUMN_DESCRIPCION + ", "
                + AppContract.ProductoEntry.COLUMN_PRECIO + ", "
                + AppContract.ProductoEntry.COLUMN_RUTA + ") VALUES ";

        db.execSQL(insertProducto + "('Manzana', 'Fruta roja y verde', 1.20, 'manzana')");
        db.execSQL(insertProducto + "('Leche', 'Entera 1L', 0.95, 'leche')");
        db.execSQL(insertProducto + "('Pan', 'Barra Artesanal', 1.10, 'pan')");
        db.execSQL(insertProducto + "('Huevos', 'Docena camperos', 2.30, 'huevos')");
        db.execSQL(insertProducto + "('Donut', 'Donut rosa', 1.50, 'donut')");
        db.execSQL(insertProducto + "('Perrito Caliente', 'Perrito ketchup y mostaza', 1.20, 'perritocaliente')");
        db.execSQL(insertProducto + "('Hamburguesa', 'Hamburguesa de queso, lechuga y tomate', 5.20, 'hamburguesa')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL(AppContract.ProductoEntry.TABLE_DROP);
        db.execSQL(AppContract.ImagenProductoEntry.TABLE_DROP);
        db.execSQL(AppContract.UsuarioEntry.TABLE_DROP);
        onCreate(db);
    }

    /**
     * Se encarga de coger la imagen del drawable, pasarla a Bitmap y comprimirla en PNG para obtener un array de bytes
     * que si se pueden guardar en la BBDD porque con BLOB no se puede guardar una imagen tal cual
     * @param idDrawable
     * @return
     */
    private byte[] drawableABytes(int idDrawable) {
        Bitmap bitmap = BitmapFactory.decodeResource(context.getResources(), idDrawable);
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
        return stream.toByteArray();
    }
}
