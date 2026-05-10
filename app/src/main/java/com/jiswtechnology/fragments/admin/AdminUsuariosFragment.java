package com.jiswtechnology.fragments.admin;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.jiswtechnology.R;
import com.jiswtechnology.adapters.UserAdapter;
import com.jiswtechnology.models.User;

import java.util.ArrayList;
import java.util.List;

public class AdminUsuariosFragment extends Fragment {

    RecyclerView recyclerUsuarios;

    MaterialButton btnAgregarUsuario;

    List<User> userList;

    UserAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_admin_usuarios,
                container,
                false
        );

        recyclerUsuarios =
                view.findViewById(
                        R.id.recyclerUsuarios);

        btnAgregarUsuario =
                view.findViewById(
                        R.id.btnAgregarUsuario);

        recyclerUsuarios.setLayoutManager(
                new LinearLayoutManager(getContext()));

        userList = new ArrayList<>();

        // USUARIOS INICIALES

        userList.add(
                new User(
                        "Jeffersson",
                        "jeff@gmail.com",
                        "Comprador",
                        "123456"
                ));

        userList.add(
                new User(
                        "Carlos",
                        "carlos@gmail.com",
                        "Vendedor",
                        "123456"
                ));

        adapter =
                new UserAdapter(
                        getContext(),
                        userList
                );

        recyclerUsuarios.setAdapter(adapter);

        // BOTON AGREGAR

        btnAgregarUsuario.setOnClickListener(v -> {

            mostrarFormularioAgregar();
        });

        return view;
    }

    // =========================
    // FORMULARIO AGREGAR
    // =========================

    private void mostrarFormularioAgregar() {

        AlertDialog.Builder builder =
                new AlertDialog.Builder(getContext());

        builder.setTitle("Agregar Usuario");

        LinearLayout layout =
                new LinearLayout(getContext());

        layout.setOrientation(
                LinearLayout.VERTICAL);

        layout.setPadding(
                40,
                30,
                40,
                10
        );

        // NOMBRE

        EditText edtNombre =
                new EditText(getContext());

        edtNombre.setHint("Nombre");

        layout.addView(edtNombre);

        // CORREO

        EditText edtCorreo =
                new EditText(getContext());

        edtCorreo.setHint("Correo");

        layout.addView(edtCorreo);

        // ROL

        EditText edtRol =
                new EditText(getContext());

        edtRol.setHint("Rol");

        layout.addView(edtRol);

        // PASSWORD

        EditText edtPassword =
                new EditText(getContext());

        edtPassword.setHint("Contraseña");

        layout.addView(edtPassword);

        builder.setView(layout);

        // GUARDAR

        builder.setPositiveButton(
                "Guardar",
                (dialog, which) -> {

                    String nombre =
                            edtNombre
                                    .getText()
                                    .toString();

                    String correo =
                            edtCorreo
                                    .getText()
                                    .toString();

                    String rol =
                            edtRol
                                    .getText()
                                    .toString();

                    String password =
                            edtPassword
                                    .getText()
                                    .toString();

                    // VALIDAR

                    if (nombre.isEmpty()
                            || correo.isEmpty()
                            || rol.isEmpty()
                            || password.isEmpty()) {

                        Toast.makeText(
                                getContext(),
                                "Completa todos los campos",
                                Toast.LENGTH_SHORT
                        ).show();

                        return;
                    }

                    // CREAR USER

                    User user =
                            new User(
                                    nombre,
                                    correo,
                                    rol,
                                    password
                            );

                    userList.add(user);

                    adapter.notifyItemInserted(
                            userList.size() - 1);

                    Toast.makeText(
                            getContext(),
                            "Usuario agregado",
                            Toast.LENGTH_SHORT
                    ).show();
                });

        // CANCELAR

        builder.setNegativeButton(
                "Cancelar",
                null);

        builder.show();
    }
}