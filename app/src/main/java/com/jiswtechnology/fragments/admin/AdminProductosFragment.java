package com.jiswtechnology.fragments.admin;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.jiswtechnology.R;
import com.jiswtechnology.adapters.ProductAdminAdapter;
import com.jiswtechnology.models.Product;

import java.util.ArrayList;
import java.util.List;

public class AdminProductosFragment extends Fragment {

    RecyclerView recyclerProductosAdmin;

    MaterialButton btnAgregarProducto;

    List<Product> productList;

    ProductAdminAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_admin_productos,
                container,
                false
        );

        recyclerProductosAdmin =
                view.findViewById(
                        R.id.recyclerProductosAdmin);

        btnAgregarProducto =
                view.findViewById(
                        R.id.btnAgregarProducto);

        recyclerProductosAdmin.setLayoutManager(
                new LinearLayoutManager(getContext()));

        productList = new ArrayList<>();

        // PRODUCTOS INICIALES

        productList.add(
                new Product(
                        "1",
                        "RTX 4070 SUPER",
                        "$3.499.900",
                        "Tarjeta grafica gamer de alto rendimiento",
                        "android.resource://com.jiswtechnology/" + R.drawable.rtx4070
                ));

        productList.add(
                new Product(
                        "2",
                        "Intel Core i9",
                        "$2.799.900",
                        "Procesador potente para gaming y edicion",
                        "android.resource://com.jiswtechnology/" + R.drawable.i9
                ));

        adapter =
                new ProductAdminAdapter(
                        getContext(),
                        productList
                );

        recyclerProductosAdmin.setAdapter(adapter);

        // AGREGAR PRODUCTO

        btnAgregarProducto.setOnClickListener(v -> {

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

        builder.setTitle("Agregar Producto");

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

        // PRECIO

        EditText edtPrecio =
                new EditText(getContext());

        edtPrecio.setHint("Precio");

        layout.addView(edtPrecio);

        // DESCRIPCION

        EditText edtDescripcion =
                new EditText(getContext());

        edtDescripcion.setHint("Descripcion");

        layout.addView(edtDescripcion);

        // SPINNER IMAGEN

        Spinner spinnerImagen =
                new Spinner(getContext());

        String[] imagenes = {
                "RTX 4070",
                "Intel i9",
                "RAM",
                "SSD"
        };

        ArrayAdapter<String> spinnerAdapter =
                new ArrayAdapter<>(
                        getContext(),
                        android.R.layout.simple_spinner_dropdown_item,
                        imagenes
                );

        spinnerImagen.setAdapter(spinnerAdapter);

        layout.addView(spinnerImagen);

        builder.setView(layout);

        // GUARDAR

        builder.setPositiveButton(
                "Guardar",
                (dialog, which) -> {

                    String nombre =
                            edtNombre
                                    .getText()
                                    .toString();

                    String precio =
                            edtPrecio
                                    .getText()
                                    .toString();

                    String descripcion =
                            edtDescripcion
                                    .getText()
                                    .toString();

                    // VALIDAR

                    if (nombre.isEmpty()
                            || precio.isEmpty()
                            || descripcion.isEmpty()) {

                        Toast.makeText(
                                getContext(),
                                "Completa todos los campos",
                                Toast.LENGTH_SHORT
                        ).show();

                        return;
                    }

                    // IMAGEN URI

                    String imagenUri = "";

                    int seleccion =
                            spinnerImagen.getSelectedItemPosition();

                    switch (seleccion) {

                        case 0:

                            imagenUri =
                                    "android.resource://com.jiswtechnology/"
                                            + R.drawable.rtx4070;

                            break;

                        case 1:

                            imagenUri =
                                    "android.resource://com.jiswtechnology/"
                                            + R.drawable.i9;

                            break;

                        case 2:

                            imagenUri =
                                    "android.resource://com.jiswtechnology/"
                                            + R.drawable.ram;

                            break;

                        case 3:

                            imagenUri =
                                    "android.resource://com.jiswtechnology/"
                                            + R.drawable.ssd;

                            break;
                    }

                    // CREAR PRODUCTO

                    Product product =
                            new Product(
                                    String.valueOf(productList.size() + 1),
                                    nombre,
                                    precio,
                                    descripcion,
                                    imagenUri
                            );

                    productList.add(product);

                    adapter.notifyItemInserted(
                            productList.size() - 1);

                    Toast.makeText(
                            getContext(),
                            "Producto agregado",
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