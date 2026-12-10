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

public class GenerarPdf {
    public static boolean generarPdf(Context context, DatosFormulario datos){
        try {
            String nombreArchivo = "formulario.pdf";
            OutputStream fos;

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                ContentValues valores = new ContentValues();
                valores.put(MediaStore.MediaColumns.DISPLAY_NAME, nombreArchivo);
                valores.put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS);
                Uri uri = context.getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, valores);
                fos = context.getContentResolver().openOutputStream(uri);
            } else {
                File dir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                File archivo = new File(dir, nombreArchivo);
                fos = new FileOutputStream(archivo);
            }

            Document documento = new Document();
            PdfWriter.getInstance(documento, fos);
            documento.open();
            documento.add(new Paragraph("FORMULARIO"));
            documento.add(new Paragraph(" "));
            documento.add(new Paragraph("DATOS PERSONALES"));
            documento.add(new Paragraph("Nombre: " + datos.getNombre()));
            documento.add(new Paragraph(" "));
            documento.add(new Paragraph("DATOS DE CONTACTO"));
            documento.add(new Paragraph("Email: " + datos.getEmail()));
            documento.add(new Paragraph("Teléfono: " + datos.getTelefono()));
            documento.add(new Paragraph("Dirección: " + datos.getDireccion()));
            documento.close();

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

}
