package com.example.pruebasexamen;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Manage insets so the background reaches the top but content respects the status bar
        View tvWelcome = findViewById(R.id.tv_welcome);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            // Add top margin/padding to welcome text instead of main view
            if (tvWelcome != null) {
                tvWelcome.setPadding(0, systemBars.top, 0, 0);
            }
            v.setPadding(systemBars.left, 0, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Basic interactions
        MaterialButton btnLogin = findViewById(R.id.btn_login);
        TextInputEditText etEmail = findViewById(R.id.et_email);
        TextInputEditText etPassword = findViewById(R.id.et_password);

        if (btnLogin != null) {
            btnLogin.setOnClickListener(v -> {
                String email = "";
                if (etEmail != null && etEmail.getText() != null) {
                    email = etEmail.getText().toString().trim();
                }
                
                String pass = "";
                if (etPassword != null && etPassword.getText() != null) {
                    pass = etPassword.getText().toString().trim();
                }

                if (email.isEmpty() || pass.isEmpty()) {
                    Toast.makeText(this, getString(R.string.empty_fields_error), Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, getString(R.string.welcome_message, email), Toast.LENGTH_SHORT).show();
                }
            });
        }
    }
}
