package com.example.ejemplomemoriaexterna;

import android.content.Context;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;

/**
 * Se ocupa de toda la parte de almacenamiento: abre el fichero,
 * escribe, lee y controla errores. No tiene relacion directa con la interfaz.
 * Los archivos se guardan en el almacenamiento externo específico de la app:
 * Android/data/<nombrePaquete>/files
 */
public class OptionsManager {

    Context contexto;

    //constructor
    public OptionsManager(Context contexto) {
        this.contexto = contexto.getApplicationContext();
    }

    /**
     * Metodo para guardar la información
     * @param tipo el nombre del archivo sin ruta
     * @param datos texto que se quiere escribir
     */
    public void guardar(String tipo, String datos) throws IOException {

        // Referencia al archivo dentro del directorio de almacenamiento externo de la app
        File file = new File(contexto.getExternalFilesDir(null), tipo);

        // Abre el flujo de escritura en búfer con codificación UTF-8 en modo anexo (append = true)
        try(BufferedWriter bufferedWriter = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(file, true), StandardCharsets.UTF_8))){
            // Escribe el texto en el archivo
            bufferedWriter.write(datos);
            // Agrega un salto de línea
            bufferedWriter.newLine();
        }
    }

    public String leer(String archivo) throws IOException {

        // Objeto StringBuilder para ir acumulando las líneas leídas
        // Es una manera de añadir el contenido mas eficiente que el String
        StringBuilder stringBuilder = new StringBuilder();

        // Referencia al archivo dentro del directorio de almacenamiento externo de la app
        File file = new File(contexto.getExternalFilesDir(null), archivo);

        // Abre el flujo de lectura en búfer para añadir tantas lineas como tenga el archivo
        try(BufferedReader bufferedReader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))){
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
