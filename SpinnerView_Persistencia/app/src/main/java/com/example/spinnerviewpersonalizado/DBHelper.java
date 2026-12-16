package com.example.spinnerviewpersonalizado;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.net.ConnectException;

public class DBHelper extends SQLiteOpenHelper {

    private static DBHelper instancia;

    public DBHelper(Context context) {
        super(context.getApplicationContext(), AppContract.NAME_DATABASE, null, AppContract.VERSION_DATABASE);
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

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(AppContract.UsuarioEntry.TABLE_CREATE);
        db.execSQL(AppContract.ProductoEntry.TABLE_CREATE);
        db.execSQL(AppContract.ImagenProductoEntry.TABLE_CREATE);

        db.execSQL("INSERT INTO "+AppContract.UsuarioEntry.TABLE_NAME + " (" + AppContract.UsuarioEntry.COLUMN_ID + ", "
                + AppContract.UsuarioEntry.COLUMN_NAME + ", " + AppContract.UsuarioEntry.COLUMN_PASSWORD + ", "
                + AppContract.UsuarioEntry.COLUMN_LOGO + ") VALUES (1, 'admin', 'admin', 1)");
        db.execSQL("INSERT INTO " + AppContract.UsuarioEntry.TABLE_NAME + " (" + AppContract.UsuarioEntry.COLUMN_ID + ", "
                + AppContract.UsuarioEntry.COLUMN_NAME + ", " + AppContract.UsuarioEntry.COLUMN_PASSWORD + ", "
                + AppContract.UsuarioEntry.COLUMN_LOGO + ") VALUES (2, 'user', '1234', 2)");


    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
}
