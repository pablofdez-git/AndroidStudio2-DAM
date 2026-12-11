package com.example.ejemplopersistencia2;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DBHelper extends SQLiteOpenHelper {

    //instancia unica de la base de datos
    //static es para que pertenezca a la clase y no a ningun objeto
    private static DBHelper instance;

    //Constructor
    //Sera privado porque no queremos que nadie haga "new DBHelper()"
    //esto obliga a utilizar en toda la app getInstance
    private DBHelper(@Nullable Context context) {
        super(context, AppContract.NAME_DATABASE,null,AppContract.VERSION_DATABASE);
    }

    public static synchronized DBHelper getInstance(Context context){
        if(instance == null){
            instance = new DBHelper(context);
        }
        return instance;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(AppContract.CategoriaEntry.SQL_INITIAL);
        db.execSQL(AppContract.ProductoEntry.SQL_INITIAL);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL(AppContract.ProductoEntry.SQL_DELETE);
        db.execSQL(AppContract.CategoriaEntry.SQL_DELETE);
        onCreate(db);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        db.setForeignKeyConstraintsEnabled(true);
        super.onConfigure(db);
    }
}
