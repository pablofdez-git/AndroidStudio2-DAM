package com.example.spinnerviewpersonalizado.main;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.spinnerviewpersonalizado.R;
import com.example.spinnerviewpersonalizado.dao.UsuarioDAO;
import com.example.spinnerviewpersonalizado.modelos.Usuario;

public class ActivityLogin extends AppCompatActivity {

    private EditText etUsuario;
    private EditText etPassword;
    private ImageView ivLogo;
    private Button btnLogin;
    private UsuarioDAO usuarioDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etUsuario = findViewById(R.id.etUsuario);
        etPassword = findViewById(R.id.etPassword);
        ivLogo = findViewById(R.id.ivLogo);
        btnLogin = findViewById(R.id.btnLogin);
        usuarioDAO = new UsuarioDAO(this);

        //Validar credenciales
        btnLogin.setOnClickListener((new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = etUsuario.getText().toString().trim();
                String password = etPassword.getText().toString().trim();
                Usuario usuario = usuarioDAO.obtenerPorNombre(nombre);

                if(usuario!= null && usuario.getContraseña().equals(password)){
                    Intent intent = new Intent(ActivityLogin.this, MainActivity.class);
                    intent.putExtra("usuarioId", usuario.getId());
                    startActivity(intent);
                } else {
                    ivLogo.setImageResource(R.drawable.logo_default);
                }
            }
        }));


    }
}