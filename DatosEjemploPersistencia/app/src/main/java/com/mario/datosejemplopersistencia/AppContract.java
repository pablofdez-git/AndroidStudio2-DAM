package com.mario.datosejemplopersistencia;

public class AppContract {

    private AppContract() {
    }

    public static final String NAME_DATABASE = "mi_base_de_datos.db";

    public static final int VERSION_DATABASE=1;


    public static class CategoriaEntry {
        public static final String COLUMN_ID="id";
        public static final String COLUMN_NAME="nombre";

        public static final String TABLE_NAME="categoria";

        public static final String TABLE_CREATE="CREATE TABLE " +TABLE_NAME+ "(" + COLUMN_ID+ " INTEGER PRIMARY KEY AUTOINCREMENT, " +COLUMN_NAME+ " TEXT NOT NULL);";
        public static final String SQL_DELETE="DROP TABLE IF EXISTS "+TABLE_NAME;

    }

    public static class ProductoEntry {
        public static final String COLUMN_ID_PRODUCTO="id";
        public static final String COLUMN_NAME_PRODUCTO="nombre";
        public static final String COLUMN_PRECIO_PRODUCTO="precio";
        public static final String COLUMN_CATEGORIA_PRODUCTO="categoria";
        public static final String COLUMN_IMAGEN_PRODUCTO="imagen";

        public static final String TABLE_NAME_PRODUCTO="producto";

        public static final String TABLE_CREATE_PRODUCTO = "CREATE TABLE " + TABLE_NAME_PRODUCTO + " (" + COLUMN_ID_PRODUCTO + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_NAME_PRODUCTO + " TEXT NOT NULL, " + COLUMN_PRECIO_PRODUCTO + " REAL NOT NULL, " + COLUMN_CATEGORIA_PRODUCTO + " INTEGER NOT NULL, " +
                COLUMN_IMAGEN_PRODUCTO + " BLOB, " + "FOREIGN KEY (" + COLUMN_CATEGORIA_PRODUCTO + ") REFERENCES " + CategoriaEntry.TABLE_NAME + " (" + CategoriaEntry.COLUMN_ID + ") ON DELETE CASCADE" + ");";

        public static final String SQL_DELETE_PRODUCTO="DROP TABLE IF EXISTS "+TABLE_NAME_PRODUCTO ;

    }


}
