package com.example.ejaimaciones;

import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.RotateAnimation;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView etiqueta;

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

        etiqueta = findViewById(R.id.tvEtiqueta);

        AnimationSet animacion = new AnimationSet(true);
        RotateAnimation rotacion = new RotateAnimation(0,360, 50, 50);
        rotacion.setDuration(3000);



        //Animation combinacion = AnimationUtils.loadAnimation(MainActivity.this, R.anim.combinacion);
        // mantener la posición cuando se acabe
        //combinacion.setFillAfter(true);

        // Iniciar la animación
        //etiqueta.startAnimation(combinacion);
    }
}