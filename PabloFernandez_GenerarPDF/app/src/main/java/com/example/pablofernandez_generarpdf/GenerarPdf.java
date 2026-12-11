package com.example.pablofernandez_generarpdf;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

//& Clase utilitaria encargada de construir el documento PDF y guardarlo en la carpeta de Descargas
public class GenerarPdf {
    
    //& Genera el archivo PDF con los datos del formulario según la versión del sistema operativo
    public static boolean generarPdf(Context context, DatosFormulario datos){
        try {
            String nombreArchivo = "formulario.pdf";
            OutputStream fos;

            //& Android 10 (API 29+) usa Scoped Storage: se insertan metadatos en MediaStore para escribir en Descargas sin requerir permisos especiales
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                ContentValues valores = new ContentValues();
                valores.put(MediaStore.MediaColumns.DISPLAY_NAME, nombreArchivo);
                valores.put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS);
                Uri uri = context.getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, valores);
                fos = context.getContentResolver().openOutputStream(uri);
            } else {
                //& Android 9 o inferior: usa la ruta física directa a la carpeta de Descargas mediante FileOutputStream
                File dir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                File archivo = new File(dir, nombreArchivo);
                fos = new FileOutputStream(archivo);
            }

            //& Construye el documento iText y lo vincula con el flujo de salida (OutputStream)
            Document documento = new Document();
            PdfWriter.getInstance(documento, fos);
            documento.open();
            
            //& Escribe las secciones y datos del formulario dentro del documento PDF
            documento.add(new Paragraph("FORMULARIO"));
            documento.add(new Paragraph(" "));
            documento.add(new Paragraph("DATOS PERSONALES"));
            documento.add(new Paragraph("Nombre: " + datos.getNombre()));
            documento.add(new Paragraph(" "));
            documento.add(new Paragraph("DATOS DE CONTACTO"));
            documento.add(new Paragraph("Email: " + datos.getEmail()));
            documento.add(new Paragraph("Teléfono: " + datos.getTelefono()));
            documento.add(new Paragraph("Dirección: " + datos.getDireccion()));
            
            //& Finaliza la estructura del PDF y guarda el archivo en disco
            documento.close();

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

}
