package com.example.spinnerviewpersonalizado.bbdd;

public class AppContract {

    private AppContract(){

    }

    public static final String NAME_DATABASE = "Tarea.db";

    public static final int VERSION_DATABASE = 1;

    public static class UsuarioEntry {
        public static final String TABLE_NAME = "Usuario";
        public static final String COLUMN_ID = "id";
        public static final String COLUMN_NAME = "nombre";
        public static final String COLUMN_PASSWORD = "contraseña";
        public static final String COLUMN_LOGO = "imagenes";

        public static final String TABLE_CREATE="CREATE TABLE " +TABLE_NAME+ "(" + COLUMN_ID+ " INTEGER PRIMARY KEY AUTOINCREMENT, " +COLUMN_NAME+ " TEXT NOT NULL UNIQUE, "
                + COLUMN_PASSWORD + " TEXT NOT NULL, " + COLUMN_LOGO + " BLOB )";
        public static final String TABLE_DROP = "DROP TABLE IF EXISTS " + TABLE_NAME;
    }

    public static class ProductoEntry {
        public static final String TABLE_NAME = "Producto";
        public static final String COLUMN_ID = "id";
        public static final String COLUMN_NAME = "nombre";
        public static final String COLUMN_DESCRIPCION = "descripcion";
        public static final String COLUMN_PRECIO = "precio";
        public static final String COLUMN_RUTA = "ruta";
        public static final String COLUMN_USUARIO_ID = "usuario_id";
        public static final String COLUMN_IMAGEN_ID = "imagen_id";

        public static final String TABLE_CREATE="CREATE TABLE " +TABLE_NAME+ "(" + COLUMN_ID+ " INTEGER PRIMARY KEY AUTOINCREMENT, " +COLUMN_NAME+ " TEXT NOT NULL, "
                + COLUMN_DESCRIPCION + " TEXT NULL, " + COLUMN_PRECIO + " DOUBLE NOT NULL, " + COLUMN_RUTA + " TEXT, " + COLUMN_USUARIO_ID + " INTEGER NOT NULL DEFAULT 0, "
                + COLUMN_IMAGEN_ID + " INTEGER, FOREIGN KEY (" + COLUMN_IMAGEN_ID + ") REFERENCES " + ImagenProductoEntry.TABLE_NAME + "(" + ImagenProductoEntry.COLUMN_ID + ") )";
        public static final String TABLE_DROP = "DROP TABLE IF EXISTS " + TABLE_NAME;

    }
        public static class ImagenProductoEntry{
        public static final String TABLE_NAME = "ImagenProducto";
        public static final String COLUMN_ID = "id";
        public static final String COLUMN_IMAGEN = "imagen";
        public static final String TABLE_CREATE="CREATE TABLE " +TABLE_NAME+ "(" + COLUMN_ID+ " INTEGER PRIMARY KEY AUTOINCREMENT, " + COLUMN_IMAGEN + " BLOB NOT NULL )";

        public static final String TABLE_DROP = "DROP TABLE IF EXISTS " + TABLE_NAME;

    }



}
