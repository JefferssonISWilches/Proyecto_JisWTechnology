package com.jiswtechnology.fragments.seller;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.jiswtechnology.R;
import com.jiswtechnology.activities.LoginActivity;

public class SellerPerfilFragment extends Fragment {

    TextInputEditText edtNombre;
    TextInputEditText edtApellido;
    TextInputEditText edtTelefono;
    TextInputEditText edtCorreo;

    MaterialButton btnGuardar;
    MaterialButton btnCambiarPassword;
    MaterialButton btnCerrarSesion;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_seller_perfil,
                container,
                false
        );

        edtNombre =
                view.findViewById(R.id.edtNombreSeller);

        edtApellido =
                view.findViewById(R.id.edtApellidoSeller);

        edtTelefono =
                view.findViewById(R.id.edtTelefonoSeller);

        edtCorreo =
                view.findViewById(R.id.edtCorreoSeller);

        btnGuardar =
                view.findViewById(R.id.btnGuardarSeller);

        btnCambiarPassword =
                view.findViewById(R.id.btnPasswordSeller);

        btnCerrarSesion =
                view.findViewById(R.id.btnCerrarSesionSeller);

        // GUARDAR

        btnGuardar.setOnClickListener(v -> {

            Toast.makeText(
                    getContext(),
                    "Perfil actualizado",
                    Toast.LENGTH_SHORT
            ).show();
        });

        // PASSWORD

        btnCambiarPassword.setOnClickListener(v -> {

            Toast.makeText(
                    getContext(),
                    "Cambio de contraseña disponible",
                    Toast.LENGTH_SHORT
            ).show();
        });

        // CERRAR SESION

        btnCerrarSesion.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            getActivity(),
                            LoginActivity.class
                    );

            startActivity(intent);

            requireActivity().finish();
        });

        return view;
    }
}