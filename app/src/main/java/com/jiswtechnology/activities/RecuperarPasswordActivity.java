package com.jiswtechnology.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.jiswtechnology.R;

public class RecuperarPasswordActivity
        extends AppCompatActivity {

    TextInputEditText edtCorreo;

    MaterialButton btnEnviar;

    TextView txtVolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(
                R.layout.activity_recuperar_password);

        edtCorreo =
                findViewById(R.id.edtCorreoRecuperacion);

        btnEnviar =
                findViewById(R.id.btnEnviarCorreo);

        txtVolver =
                findViewById(R.id.txtVolverLogin);

        btnEnviar.setOnClickListener(v -> validarCorreo());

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

    private void validarCorreo() {

        String correo =
                edtCorreo.getText().toString().trim();

        if (correo.isEmpty()) {

            edtCorreo.setError("Ingrese un correo");

            return;
        }

        if (!Patterns.EMAIL_ADDRESS
                .matcher(correo)
                .matches()) {

            edtCorreo.setError("Correo inválido");

            return;
        }

        Toast.makeText(
                this,
                "Enlace enviado correctamente",
                Toast.LENGTH_LONG
        ).show();
    }
}