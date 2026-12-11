package com.example.pablofernandez_examen2;

import android.os.Bundle;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Detalles_pelicula extends AppCompatActivity {

    TextView titulo;
    TextView seleccionDia;
    TextView seleccionHora;
    Spinner spinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detalles_pelicula);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.detalles), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        //referencias
        titulo = findViewById(R.id.tv_tituloDetalles);
        seleccionDia = findViewById(R.id.tv_seleccionarDia);
        seleccionHora = findViewById(R.id.tv_seleccionarHora);
        spinner = findViewById(R.id.spinner);

        //Recoge y setea el titulo
        String tituloPelicula = getIntent().getStringExtra("titulo");
        titulo.setText(tituloPelicula);

        //Seleccion dia
        seleccionDia.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                java.util.Calendar calendar = java.util.Calendar.getInstance();
                int dia = calendar.get(java.util.Calendar.DAY_OF_MONTH);
                int mes = calendar.get(java.util.Calendar.MONTH);
                int anio = calendar.get(java.util.Calendar.YEAR);

                android.app.DatePickerDialog datePickerDialog = new android.app.DatePickerDialog(Detalles_pelicula.this,
                        new android.app.DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(android.widget.DatePicker view, int year, int month, int dayOfMonth) {
                                seleccionDia.setText(dayOfMonth + "/" + (month + 1) + "/" + year);
                            }
                        }, anio, mes, dia);
                datePickerDialog.show();
            }
        });

        // Seleccion Hora
        seleccionHora.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                java.util.Calendar calendar = java.util.Calendar.getInstance();
                int horas = calendar.get(java.util.Calendar.HOUR_OF_DAY);
                int min = calendar.get(java.util.Calendar.MINUTE);
                
                android.app.TimePickerDialog hora = new android.app.TimePickerDialog(Detalles_pelicula.this,
                        new android.app.TimePickerDialog.OnTimeSetListener() {
                            @Override
                            public void onTimeSet(android.widget.TimePicker view, int hourOfDay, int minute) {
                                seleccionHora.setText(String.format("%02d", hourOfDay) + ":" + String.format("%02d", minute));
                            }
                        }, horas, min, true);
                hora.show();
            }
        });

    }
}