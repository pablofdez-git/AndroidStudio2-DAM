package com.example.practica1_pablofernandez;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ProgressBar;

import androidx.appcompat.app.AppCompatActivity;

public class splashActivity extends AppCompatActivity {

    private ProgressBar progressBar;
    private final Handler handler = new Handler(Looper.getMainLooper());

    // Cada 300 ms avanza 10; al llegar a 100 abre Main y cierra la splash
    private final Runnable avanzar = new Runnable() {
        @Override
        public void run() {
            progressBar.setProgress(progressBar.getProgress() + 10);
            if (progressBar.getProgress() < progressBar.getMax()) {
                handler.postDelayed(this, 300);
            } else {
                startActivity(new Intent(splashActivity.this, MainActivity.class));
                finish(); // no se puede volver a la splash
            }
        }
    };


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        progressBar = findViewById(R.id.progressBar);
        handler.postDelayed(avanzar, 300);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(avanzar);
    }
}