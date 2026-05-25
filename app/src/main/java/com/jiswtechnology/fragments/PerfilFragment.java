package com.jiswtechnology.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;
import com.jiswtechnology.activities.PedidosActivity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;

import com.google.firebase.auth.FirebaseAuth;

import com.jiswtechnology.activities.LoginActivity;
import com.jiswtechnology.R;

public class PerfilFragment extends Fragment {

    EditText edtPasswordActual;
    EditText edtPasswordNueva;
    EditText edtPasswordConfirmar;

    MaterialButton btnGuardarPassword;

    MaterialButton btnGuardarPerfil;

    MaterialButton btnCerrarSesion;

    MaterialButton btnMisPedidos;

    FirebaseAuth mAuth;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_perfil,
                container,
                false
        );

        // FIREBASE

        mAuth = FirebaseAuth.getInstance();

        // COMPONENTES

        edtPasswordActual =
                view.findViewById(R.id.edtPasswordActual);

        edtPasswordNueva =
                view.findViewById(R.id.edtPasswordNueva);

        edtPasswordConfirmar =
                view.findViewById(R.id.edtPasswordConfirmar);

        btnGuardarPassword =
                view.findViewById(R.id.btnGuardarPassword);

        btnGuardarPerfil =
                view.findViewById(R.id.btnGuardarPerfil);

        btnCerrarSesion =
                view.findViewById(R.id.btnCerrarSesion);

        btnMisPedidos =
                view.findViewById(R.id.btnMisPedidos);

        // GUARDAR PERFIL

        btnGuardarPerfil.setOnClickListener(v -> {

            Toast.makeText(
                    getContext(),
                    "Datos actualizados",
                    Toast.LENGTH_SHORT
            ).show();
        });

        // ACTUALIZAR PASSWORD

        btnGuardarPassword.setOnClickListener(v -> {

            String actual =
                    edtPasswordActual.getText().toString().trim();

            String nueva =
                    edtPasswordNueva.getText().toString().trim();

            String confirmar =
                    edtPasswordConfirmar.getText().toString().trim();

            if (TextUtils.isEmpty(actual)
                    || TextUtils.isEmpty(nueva)
                    || TextUtils.isEmpty(confirmar)) {

                Toast.makeText(
                        getContext(),
                        "Completa todos los campos",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            if (!nueva.equals(confirmar)) {

                Toast.makeText(
                        getContext(),
                        "Las contraseñas no coinciden",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            if (nueva.length() < 6) {

                Toast.makeText(
                        getContext(),
                        "Minimo 6 caracteres",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            Toast.makeText(
                    getContext(),
                    "Contraseña actualizada",
                    Toast.LENGTH_SHORT
            ).show();

            edtPasswordActual.setText("");

            edtPasswordNueva.setText("");

            edtPasswordConfirmar.setText("");
        });

        // ====================================
        // CERRAR SESION FIREBASE
        // ====================================

        btnCerrarSesion.setOnClickListener(v -> {

            // LOGOUT FIREBASE

            mAuth.signOut();

            Toast.makeText(
                    getContext(),
                    "Sesión cerrada",
                    Toast.LENGTH_SHORT
            ).show();

            Intent intent =
                    new Intent(
                            getActivity(),
                            LoginActivity.class
                    );

            // LIMPIAR PILA

            intent.addFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK
                            | Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);

            requireActivity().finish();
        });

        // MIS PEDIDOS

        btnMisPedidos.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            getActivity(),
                            PedidosActivity.class
                    );

            startActivity(intent);
        });

        return view;
    }
}