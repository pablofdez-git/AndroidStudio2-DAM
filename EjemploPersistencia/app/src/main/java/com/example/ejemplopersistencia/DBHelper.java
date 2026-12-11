package com.example.ejemplopersistencia;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

/**
 * Clase auxiliar que gestiona la conexion a bbdd (SQLite)
 * Utilizar el patron Singleton, en toda la aplicacion solo va a existir una instancia
 */

public class DBHelper extends SQLiteOpenHelper {

    //instancia unica de la base de datos
    //static es para que pertenezca a la clase y no a ningun objeto
    private static DBHelper instance;

    //Constructor
    //Sera privado porque no queremos que nadie haga "new DBHelper()"
    //esto obliga a utilizar en toda la app getInstance
    private DBHelper(@Nullable Context context) {
        super(context, UsuarioContract.NAME_DATABASE,null,UsuarioContract.VERSION_DATABASE);
    }

    /**
     *
     * @param context
     * @return
     */
    public static synchronized DBHelper getInstance(Context context){
        if(instance == null){
            instance = new DBHelper(context);
        }
        return instance;
    }

    /**
     * Se encarga de crear las tablas
     * @param db The database.
     */
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(UsuarioContract.SQL_INITIAL);
    }

    /**
     *
     * @param db La base de datos.
     * @param oldVersion La version antigua de la base de datos.
     * @param newVersion La version nueva de la base de datos.
     */
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL(UsuarioContract.SQL_DELETE);
        onCreate(db);
    }
}
