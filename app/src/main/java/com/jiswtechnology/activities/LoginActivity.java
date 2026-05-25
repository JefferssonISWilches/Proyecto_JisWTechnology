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

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import com.jiswtechnology.R;

import java.util.concurrent.Executor;

public class LoginActivity extends AppCompatActivity {

    TextInputEditText edtCorreo;
    TextInputEditText edtPassword;

    MaterialButton btnLogin;
    MaterialButton btnBiometrico;

    TextView txtRecuperarPassword;
    TextView txtRegistrarse;

    FirebaseAuth mAuth;

    FirebaseFirestore firestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_login);

        // FIREBASE

        mAuth = FirebaseAuth.getInstance();

        firestore = FirebaseFirestore.getInstance();

        // COMPONENTES

        edtCorreo =
                findViewById(R.id.edtCorreo);

        edtPassword =
                findViewById(R.id.edtPassword);

        btnLogin =
                findViewById(R.id.btnLogin);

        btnBiometrico =
                findViewById(R.id.btnBiometrico);

        txtRecuperarPassword =
                findViewById(R.id.txtRecuperarPassword);

        txtRegistrarse =
                findViewById(R.id.txtRegistrarse);

        // LOGIN NORMAL

        btnLogin.setOnClickListener(v -> {

            loginFirebase();
        });

        // LOGIN BIOMETRICO

        btnBiometrico.setOnClickListener(v -> {

            biometricLogin();
        });

        // RECUPERAR PASSWORD

        txtRecuperarPassword.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            LoginActivity.this,
                            RecuperarPasswordActivity.class
                    );

            startActivity(intent);
        });

        // REGISTRO

        txtRegistrarse.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            LoginActivity.this,
                            RegisterActivity.class
                    );

            startActivity(intent);
        });
    }

    // ====================================
    // LOGIN FIREBASE
    // ====================================

    private void loginFirebase() {

        String correo =
                edtCorreo.getText().toString().trim();

        String password =
                edtPassword.getText().toString().trim();

        // VALIDAR

        if (correo.isEmpty()
                || password.isEmpty()) {

            Toast.makeText(
                    this,
                    "Completa todos los campos",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        // LOGIN

        mAuth.signInWithEmailAndPassword(
                correo,
                password
        ).addOnCompleteListener(task -> {

            if (task.isSuccessful()) {

                FirebaseUser user =
                        mAuth.getCurrentUser();

                if (user != null) {

                    abrirDashboardSegunRol(user);
                }

            } else {

                Toast.makeText(
                        this,
                        "Correo o contraseña incorrectos",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }

    // ====================================
    // BIOMETRIA
    // ====================================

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
                                            "Autenticación biométrica exitosa",
                                            Toast.LENGTH_SHORT
                                    ).show();

                                    FirebaseUser currentUser =
                                            mAuth.getCurrentUser();

                                    if (currentUser != null) {

                                        abrirDashboardSegunRol(currentUser);

                                    } else {

                                        Toast.makeText(
                                                LoginActivity.this,
                                                "Primero inicia sesión normalmente",
                                                Toast.LENGTH_LONG
                                        ).show();
                                    }
                                }
                            });

            BiometricPrompt.PromptInfo promptInfo =
                    new BiometricPrompt.PromptInfo.Builder()
                            .setTitle("Login biométrico")
                            .setSubtitle("Use su huella para ingresar")
                            .setNegativeButtonText("Cancelar")
                            .build();

            biometricPrompt.authenticate(promptInfo);

        } else {

            Toast.makeText(
                    this,
                    "Biometría no disponible",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    // ====================================
    // ABRIR DASHBOARD SEGUN ROL
    // ====================================

    private void abrirDashboardSegunRol(
            FirebaseUser user) {

        firestore.collection("usuarios")
                .document(user.getUid())
                .get()
                .addOnSuccessListener(documentSnapshot -> {

                    if (documentSnapshot.exists()) {

                        String rol =
                                documentSnapshot.getString("rol");

                        // ADMIN

                        if ("admin".equals(rol)) {

                            startActivity(
                                    new Intent(
                                            LoginActivity.this,
                                            AdminDashboardActivity.class
                                    ));

                            // VENDEDOR

                        } else if ("vendedor".equals(rol)) {

                            startActivity(
                                    new Intent(
                                            LoginActivity.this,
                                            SellerDashboardActivity.class
                                    ));

                            // COMPRADOR

                        } else {

                            startActivity(
                                    new Intent(
                                            LoginActivity.this,
                                            MainActivity.class
                                    ));
                        }

                        finish();

                    } else {

                        Toast.makeText(
                                this,
                                "Usuario sin rol",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                });
    }
}