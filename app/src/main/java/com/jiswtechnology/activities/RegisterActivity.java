package com.jiswtechnology.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.jiswtechnology.R;
import com.jiswtechnology.firebase.FirebaseManager;

import java.util.HashMap;
import java.util.Map;

public class RegisterActivity
        extends AppCompatActivity {

    TextInputEditText edtNombre,
            edtCorreo,
            edtPassword;

    MaterialButton btnRegistrar;

    FirebaseFirestore firestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_register);

        firestore =
                FirebaseFirestore.getInstance();

        edtNombre =
                findViewById(R.id.edtNombre);

        edtCorreo =
                findViewById(R.id.edtCorreo);

        edtPassword =
                findViewById(R.id.edtPassword);

        btnRegistrar =
                findViewById(R.id.btnRegistrar);

        btnRegistrar.setOnClickListener(v -> {

            registrarUsuario();
        });
    }

    private void registrarUsuario() {

        String nombre =
                edtNombre.getText().toString().trim();

        String correo =
                edtCorreo.getText().toString().trim();

        String password =
                edtPassword.getText().toString().trim();

        if (nombre.isEmpty()
                || correo.isEmpty()
                || password.isEmpty()) {

            Toast.makeText(
                    this,
                    "Completa todos los campos",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        FirebaseManager.auth
                .createUserWithEmailAndPassword(
                        correo,
                        password
                ).addOnCompleteListener(task -> {

                    if (task.isSuccessful()) {

                        FirebaseUser user =
                                FirebaseManager.auth
                                        .getCurrentUser();

                        // FIRESTORE

                        Map<String, Object> usuario =
                                new HashMap<>();

                        usuario.put("uid", user.getUid());

                        usuario.put("nombre", nombre);

                        usuario.put("correo", correo);

                        usuario.put("rol", "comprador");

                        firestore.collection("usuarios")
                                .document(user.getUid())
                                .set(usuario);

                        Toast.makeText(
                                this,
                                "Usuario registrado",
                                Toast.LENGTH_SHORT
                        ).show();

                        startActivity(
                                new Intent(
                                        RegisterActivity.this,
                                        LoginActivity.class
                                ));

                        finish();

                    } else {

                        Toast.makeText(
                                this,
                                "Error al registrar",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                });
    }
}
