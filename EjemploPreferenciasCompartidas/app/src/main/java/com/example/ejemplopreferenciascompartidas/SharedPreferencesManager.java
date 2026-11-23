package com.example.ejemplopreferenciascompartidas;

import android.content.Context;
import android.content.SharedPreferences;

public class SharedPreferencesManager {

    private SharedPreferences sharedPreferences;    // a traves de este objeto podremos leer las preferencias guardadas
    private SharedPreferences.Editor editor;        //para guardar o modificar las preferencias

    // constructor
    public SharedPreferencesManager(Context contexto) {
        //abrir o crear el documento XML donde se guardan las preferencias
        sharedPreferences = contexto.getSharedPreferences("MisPref", Context.MODE_PRIVATE);
        //abrir el editor para modificar o añadir cambios
        editor = sharedPreferences.edit();
    }

    //Metodo para guardar las preferencias en el archivo XML
    public void guardarPreferencias(String dato){
        //guarda el dato que queramos en la etiqueta dato. Si es nuevo lo creo y sino lo sobreescribe
        editor.putString("dato", dato);
        //confirmar la accion
        editor.apply(); //el apply realiza la accion de manera asincrona
    }

    //Recuperar el dato guardado en las preferencias

    public String recuperarPreferencias(){
        return sharedPreferences.getString("dato", "sin valor");
    }

    //eliminar las preferencias que ya exista
    public void eleminarpreferencias(){
        //eliminar todas las preferencias
        editor.clear();
        editor.apply();
        //si quisiera solo eliminar una de las preferencias
        editor.remove("dato");
    }
}
