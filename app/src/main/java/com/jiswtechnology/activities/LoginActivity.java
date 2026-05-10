package com.jiswtechnology.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.jiswtechnology.R;

import java.util.concurrent.Executor;

public class LoginActivity extends AppCompatActivity {

    TextInputEditText edtCorreo, edtPassword;

    MaterialButton btnLogin;

    TextView txtRecuperarPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        edtCorreo = findViewById(R.id.edtCorreo);

        edtPassword = findViewById(R.id.edtPassword);

        btnLogin = findViewById(R.id.btnLogin);

        txtRecuperarPassword =
                findViewById(R.id.txtRecuperarPassword);

        btnLogin.setOnClickListener(v -> {

            String correo =
                    edtCorreo.getText().toString().trim();

            String password =
                    edtPassword.getText().toString().trim();

            // VALIDAR CAMPOS

            if (correo.isEmpty() || password.isEmpty()) {

                Toast.makeText(
                        this,
                        "Completa todos los campos",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            // ADMIN

            if (correo.equals("admin@jisw.com")
                    && password.equals("admin123")) {

                Intent intent =
                        new Intent(
                                LoginActivity.this,
                                AdminDashboardActivity.class
                        );

                startActivity(intent);

                finish();

                return;
            }

            // VENDEDOR

            if (correo.equals("vendedor@jisw.com")
                    && password.equals("vendedor123")) {

                Intent intent =
                        new Intent(
                                LoginActivity.this,
                                SellerDashboardActivity.class
                        );

                startActivity(intent);

                finish();

                return;
            }

            // COMPRADOR

            Intent intent =
                    new Intent(
                            LoginActivity.this,
                            MainActivity.class
                    );

            startActivity(intent);

            finish();
        });

        txtRecuperarPassword.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            LoginActivity.this,
                            RecuperarPasswordActivity.class
                    );

            startActivity(intent);
        });

        biometricLogin();
    }

    private void login() {

        String correo =
                edtCorreo.getText().toString().trim();

        String password =
                edtPassword.getText().toString().trim();

        if (correo.isEmpty() || password.isEmpty()) {

            Toast.makeText(
                    this,
                    "Complete todos los campos",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        Intent intent =
                new Intent(
                        LoginActivity.this,
                        MainActivity.class
                );

        startActivity(intent);

        finish();
    }

    private void biometricLogin() {

        BiometricManager biometricManager =
                BiometricManager.from(this);

        if (biometricManager.canAuthenticate(
                BiometricManager.Authenticators.BIOMETRIC_STRONG)
                == BiometricManager.BIOMETRIC_SUCCESS) {

            Executor executor =
                    ContextCompat.getMainExecutor(this);

            BiometricPrompt biometricPrompt =
                    new BiometricPrompt(
                            this,
                            executor,
                            new BiometricPrompt.AuthenticationCallback() {

                                @Override
                                public void onAuthenticationSucceeded(
                                        @NonNull
                                        BiometricPrompt.AuthenticationResult result) {

                                    super.onAuthenticationSucceeded(result);

                                    Toast.makeText(
                                            LoginActivity.this,
                                            "Autenticación exitosa",
                                            Toast.LENGTH_SHORT
                                    ).show();
                                }
                            });

            BiometricPrompt.PromptInfo promptInfo =
                    new BiometricPrompt.PromptInfo.Builder()
                            .setTitle("Login biométrico")
                            .setSubtitle("Use su huella para ingresar")
                            .setNegativeButtonText("Cancelar")
                            .build();

            biometricPrompt.authenticate(promptInfo);
        }
    }
}