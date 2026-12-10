package com.example.ejemplopersistencia2;

public class AppContract {

    private AppContract(){
    }

    //nombre de la base de datos
    public static final String NAME_DATABASE = "mi_base_de_datos.db";
    //version de la base de datos
    public static final int VERSION_DATABASE = 1;
    //nombre de las columnas
    public static final class CategoriaEntry{
        //NOMBRE DE LAS COLUMNAS
        public static final String COLUMN_ID = "id";
        public static final String COLUMN_NAME = "nombre";
        //NOMBRE DE LA TABLA
        public static final String TABLE_NAME  ="categoria";
        //Sentencia para crear las tablas por primera vez
        public static final String SQL_INITIAL = "CREATE TABLE " + TABLE_NAME + " (" + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " + COLUMN_NAME + " TEXT NOT NULL)";
        //sentencia para añadir en el metodo de Upgrade
        public static final String SQL_DELETE = "DROP TABLE IF EXIST " + TABLE_NAME;
    }
    public static final class ProductoEntry{
        public static final String COLUMN_ID = "id";
        public static final String COLUMN_NAME = "nombre";
        public static final String COLUMN_PRECIO = "precio";
        public static final String COLUMN_CATEGORIA_ID = "categoriaId";
        public static final String COLUMN_IMAGEN = "imagen";

        //nombre de la tabla
        public static final String TABLE_NAME  ="producto";
        //Sentencia para crear las tablas por primera vez
        public static final String SQL_INITIAL = "CREATE TABLE " + TABLE_NAME + " (" + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " + COLUMN_NAME + " TEXT NOT NULL, "
                + COLUMN_PRECIO + " REAL NOT NULL, " + COLUMN_CATEGORIA_ID + " INTEGER FOREIGN KEY ON DELETE CASCADE, " + COLUMN_IMAGEN + "BLOB NULL)";
        //sentencia para añadir en el metodo de Upgrade
        public static final String SQL_DELETE = "DROP TABLE IF EXIST " + TABLE_NAME;
    }
}
