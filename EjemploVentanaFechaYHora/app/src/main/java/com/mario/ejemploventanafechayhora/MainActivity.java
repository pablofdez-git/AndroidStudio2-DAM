package com.mario.ejemploventanafechayhora;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TimePicker;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;
import java.util.Date;

public class MainActivity extends AppCompatActivity {

    Button btnHora, btnFecha;
    int dia, mes, anio;
    int seg, min, horas;

    EditText editTextFecha, editTextHora;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        btnHora = findViewById(R.id.buttonHora);
        editTextHora = findViewById(R.id.editTextHora);
        btnFecha = findViewById(R.id.buttonFecha);
        editTextFecha = findViewById(R.id.editTextFecha);




        // Boton fecha
        btnFecha.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Creamos una instancia de calendario
                // Queremos la fecha actual de hoy
                Calendar calendar = Calendar.getInstance();
                dia = calendar.get(Calendar.DAY_OF_YEAR);
                // Meses enero = 0 y diciembre = 11
                mes = calendar.get(Calendar.MONTH)+2;
                anio = calendar.get(Calendar.YEAR)-1;

                DatePickerDialog datePickerDialog = new DatePickerDialog(MainActivity.this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                        editTextFecha.setText(dayOfMonth+"/"+month+"/"+year);
                    }
                },anio, mes, dia);
                datePickerDialog.show();
            }
        });

        // Boton Hora
        btnHora.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Calendar calendar = Calendar.getInstance();
                seg = calendar.get(Calendar.SECOND);
                min = calendar.get(Calendar.MINUTE);
                horas = calendar.get(Calendar.HOUR);

                TimePickerDialog hora = new TimePickerDialog(MainActivity.this, new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                        editTextHora.setText(String.format("%02d", hourOfDay)+":"+String.format("%02d", minute));
                    }
                }, horas, min, false);
                hora.show();
            }
        });




    }
}