package com.example.persistencia3;

public class AppContract {

    private AppContract() {
    }

    public static final String NAME_DATABASE = "mi_base_de_datos.db";

    public static final int VERSION_DATABASE=10;

    public static class ProductoEntry {
        public static final String COLUMN_ID_PRODUCTO="id";
        public static final String COLUMN_NAME_PRODUCTO="nombre";
        public static final String COLUMN_IMAGEN_PRODUCTO="imagen";
        public static final String TABLE_NAME_PRODUCTO="producto";
        public static final String TABLE_CREATE_PRODUCTO = "CREATE TABLE " + TABLE_NAME_PRODUCTO + " (" + COLUMN_ID_PRODUCTO + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_NAME_PRODUCTO + " TEXT, " + COLUMN_IMAGEN_PRODUCTO + " TEXT)";

        public static final String SQL_DELETE_PRODUCTO="DROP TABLE IF EXISTS "+TABLE_NAME_PRODUCTO ;

    }


}
