package com.example.persistencia3;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

public class DBHelper extends SQLiteOpenHelper {

    //Unica instancia de DBHelper que se va a utilizar
    private static DBHelper instancia;

    //Constructor privado para que nadie pueda crear otro
    private DBHelper(Context context) {
        super(context.getApplicationContext(), AppContract.NAME_DATABASE, null, AppContract.VERSION_DATABASE);
    }

    //Metodo para retornar la isntancia , si no esta inizializada se inicizliza antes
    public static synchronized DBHelper getInstance(Context context) {
        if(instancia == null){
            instancia=new DBHelper(context);
        }
        return instancia;
    }
    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        // Activa las claves foráneas para que funcione ON DELETE CASCADE
        db.setForeignKeyConstraintsEnabled(true);
    }

    //Metodo que se ejecuta cuando se abre la base de datos por primera vez y todavia no existe
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(AppContract.ProductoEntry.TABLE_CREATE_PRODUCTO);
        //Log.i("Prueba", AppContract.ProductoEntry.TABLE_CREATE_PRODUCTO);
        db.execSQL("INSERT INTO " + AppContract.ProductoEntry.TABLE_NAME_PRODUCTO +
                " (" + AppContract.ProductoEntry.COLUMN_NAME_PRODUCTO + ", " +
                AppContract.ProductoEntry.COLUMN_IMAGEN_PRODUCTO + ") VALUES ('VELAZQUEZ', 'velazquez')");


    }

    //Metodo que se ejecuta cuando aumentas la version de la base de datos(para actualizarla)
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL(AppContract.ProductoEntry.SQL_DELETE_PRODUCTO);
        //Log.i("Prueba",AppContract.ProductoEntry.SQL_DELETE_PRODUCTO);
        onCreate(db);
    }
}
