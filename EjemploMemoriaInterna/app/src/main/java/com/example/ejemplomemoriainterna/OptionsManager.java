package com.example.ejemplomemoriainterna;

import android.content.Context;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;

/**
 * Se ocupa de toda la parte de almacenamiento: abre el fichero,
 * escribe, lee y controla errores.No tiene relacion directa con la interfaz
 * los archivos se guardan en /data/data/<nombrePaquete>/files
 */
public class OptionsManager {

    Context contexto;

    //constructor
    public OptionsManager(Context contexto) {
        this.contexto = contexto.getApplicationContext();
    }

    /**
     * Metodo para guardar la informacion
     * @param archivo el nombre del archivo sin ruta
     * @param datos texto que se quiere escribir
     */
    public void guardar(String archivo, String datos) throws IOException {

        // Abre el flujo de escritura en búfer con codificación UTF-8 en modo anexo (MODE_APPEND)ç
        //abrimos el buffer para escritura. Dejamos el contenido del archivo en memoria temporal para añadirlo todo de una vez

        try(BufferedWriter bufferedWriter = new BufferedWriter(
                //El nombre del archivo sobre el que queremos escribir. El modo Append
                new OutputStreamWriter(contexto.openFileOutput(archivo, Context.MODE_APPEND), StandardCharsets.UTF_8))){
            // Escribe el texto en el archivo
            bufferedWriter.write(datos);
            // Agrega un salto de línea
            bufferedWriter.newLine();
        }
    }

    public String leer(String archivo) throws  IOException {

        // Objeto StringBuilder para ir acumulando las líneas leídas
        // Es una manera de añadir el contenido mas eficiente que el String
        StringBuilder stringBuilder = new StringBuilder();

        // Abre el flujo de lectura en búfer para añadir tantas lineas como tenga el archivo
        // Le indicamos el nombre del archivo que tiene que leer
        try(BufferedReader bufferedReader = new BufferedReader(
                new InputStreamReader(contexto.openFileInput(archivo), StandardCharsets.UTF_8))){
            // Variable temporal para guardar cada línea leída
            String linea;
            // Lee el archivo línea por línea hasta el final (null)
            while((linea = bufferedReader.readLine()) != null){
                // Concatena la línea leída y un salto de línea al acumulador
                stringBuilder.append(linea).append("\n");
            }

        }
        // Devuelve todo el texto acumulado como un String
        return stringBuilder.toString();
    }


}
