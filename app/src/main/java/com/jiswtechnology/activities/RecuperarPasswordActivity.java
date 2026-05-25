package com.jiswtechnology.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import com.google.firebase.auth.FirebaseAuth;

import com.jiswtechnology.R;

public class RecuperarPasswordActivity
        extends AppCompatActivity {

    TextInputEditText edtCorreo;

    MaterialButton btnEnviar;

    TextView txtVolver;

    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_recuperar_password);

        // FIREBASE

        mAuth = FirebaseAuth.getInstance();

        // COMPONENTES

        edtCorreo =
                findViewById(R.id.edtCorreoRecuperacion);

        btnEnviar =
                findViewById(R.id.btnEnviarCorreo);

        txtVolver =
                findViewById(R.id.txtVolverLogin);

        // BOTON ENVIAR

        btnEnviar.setOnClickListener(v -> {

            recuperarPassword();
        });

        // VOLVER LOGIN

        txtVolver.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            RecuperarPasswordActivity.this,
                            LoginActivity.class
                    );

            startActivity(intent);

            finish();
        });
    }

    // =====================================
    // RECUPERAR PASSWORD
    // =====================================

    private void recuperarPassword() {

        String correo =
                edtCorreo.getText().toString().trim();

        // VALIDAR VACIO

        if (correo.isEmpty()) {

            edtCorreo.setError(
                    "Ingrese un correo");

            return;
        }

        // VALIDAR EMAIL

        if (!Patterns.EMAIL_ADDRESS
                .matcher(correo)
                .matches()) {

            edtCorreo.setError(
                    "Correo inválido");

            return;
        }

        // FIREBASE RESET PASSWORD

        mAuth.sendPasswordResetEmail(correo)
                .addOnCompleteListener(task -> {

                    if (task.isSuccessful()) {

                        Toast.makeText(
                                this,
                                "Correo de recuperación enviado",
                                Toast.LENGTH_LONG
                        ).show();

                    } else {

                        Toast.makeText(
                                this,
                                "No se pudo enviar el correo",
                                Toast.LENGTH_LONG
                        ).show();
                    }
                });
    }
}