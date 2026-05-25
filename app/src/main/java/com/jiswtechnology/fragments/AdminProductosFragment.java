package com.jiswtechnology.fragments;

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

import com.google.firebase.firestore.DocumentSnapshot;

import com.jiswtechnology.R;
import com.jiswtechnology.adapters.ProductAdminAdapter;
import com.jiswtechnology.firebase.FirebaseManager;
import com.jiswtechnology.models.Product;

import java.util.ArrayList;
import java.util.List;

public class AdminProductosFragment extends Fragment {

    RecyclerView recyclerProductos;

    MaterialButton btnAgregarProducto;

    ProductAdminAdapter adapter;

    List<Product> productList;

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

        recyclerProductos =
                view.findViewById(R.id.recyclerProductosAdmin);

        btnAgregarProducto =
                view.findViewById(R.id.btnAgregarProducto);

        recyclerProductos.setLayoutManager(
                new LinearLayoutManager(getContext())
        );

        productList = new ArrayList<>();

        adapter =
                new ProductAdminAdapter(
                        getContext(),
                        productList
                );

        recyclerProductos.setAdapter(adapter);

        // CARGAR PRODUCTOS

        cargarProductosFirestore();

        // AGREGAR PRODUCTO

        btnAgregarProducto.setOnClickListener(v -> {

            mostrarFormularioAgregar();
        });

        return view;
    }

    // ====================================
    // CARGAR PRODUCTOS FIRESTORE
    // ====================================

    private void cargarProductosFirestore() {

        FirebaseManager.getProductosCollection()
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {

                    productList.clear();

                    for (DocumentSnapshot document :
                            queryDocumentSnapshots) {

                        Product product =
                                document.toObject(Product.class);

                        if (product != null) {

                            product.setId(document.getId());

                            productList.add(product);
                        }
                    }

                    adapter.notifyDataSetChanged();
                });
    }

    // ====================================
    // FORMULARIO AGREGAR
    // ====================================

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
                            edtNombre.getText().toString();

                    String precio =
                            edtPrecio.getText().toString();

                    String descripcion =
                            edtDescripcion.getText().toString();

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

                    // IMAGEN

                    String imagenUri = "";

                    switch (
                            spinnerImagen
                                    .getSelectedItemPosition()) {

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

                    // PRODUCTO

                    Product product =
                            new Product(
                                    "",
                                    nombre,
                                    precio,
                                    descripcion,
                                    imagenUri
                            );

                    // FIRESTORE

                    FirebaseManager.getProductosCollection()
                            .add(product)
                            .addOnSuccessListener(documentReference -> {

                                Toast.makeText(
                                        getContext(),
                                        "Producto agregado",
                                        Toast.LENGTH_SHORT
                                ).show();

                                cargarProductosFirestore();

                            }).addOnFailureListener(e -> {

                                Toast.makeText(
                                        getContext(),
                                        "Error Firestore",
                                        Toast.LENGTH_SHORT
                                ).show();
                            });
                });

        builder.setNegativeButton(
                "Cancelar",
                null);

        builder.show();
    }
}