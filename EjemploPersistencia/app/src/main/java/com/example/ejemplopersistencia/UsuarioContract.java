package com.example.ejemplopersistencia;

/**
 * Esta clase se encarga de centralizar los nombres, las constantes, la version, el nombre de la base de datos, etc.
 * Como es el unico sitio donde esta escrito, evitamos errores
 */
public final class UsuarioContract {
    //la clase es de tipo final y el constructor sera privado porque solo sirve para dar estructura
    private UsuarioContract() {
    }
    //nombre de la base de datos
    public static final String NAME_DATABASE = "mi_base_de_datos.db";
    //version de la base de datos
    public static final int VERSION_DATABASE = 1;
    //nombre de las columnas
    public static final String COLUMN_NAME = "nombre";
    public static final String COLUMN_ID = "id";
    //nombre de la tabla
    public static final String TABLE_NAME  ="usuario";
    //Sentencia para crear las tablas por primera vez
    public static final String SQL_INITIAL = "CREATE TABLE " + TABLE_NAME + " (" + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " + COLUMN_NAME + " TEXT NOT NULL)";
    //sentencia para añadir en el metodo de Upgrade
    public static final String SQL_DELETE = "DROP TABLE IF EXIST " + TABLE_NAME;
}
