package com.example.ejemplotoastpersonalizado;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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

        //los toast clasicos de android no pueden cambiarse de posicion
        //se colocan centrados en la parte inferior de la pantalla
        Toast toast = Toast.makeText(MainActivity.this, "PROBANDO TOAST", Toast.LENGTH_LONG);
        toast.show();

        //Crear un toast personalizado
        Toast toast1 = new Toast(MainActivity.this);

        TextView tv = new TextView(MainActivity.this);
        tv.setText("TOAST PERSONALIZADO");
        tv.setBackgroundColor(Color.BLACK);
        tv.setTextColor(Color.RED);
        tv.setPadding(10, 10, 10,10);

        //al toast le añadimos el formato de textView
        // View toastView = getLayoutInflater.inflate(R.layout.estilo, null);
        toast1.setView(tv);
        toast1.setDuration(Toast.LENGTH_LONG);
        //gravity, desplazamiento horizontal y desplazamiento vertical
        toast1.setGravity(Gravity.CENTER, 0, 0);
        toast1.show();


    }
}