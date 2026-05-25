package com.jiswtechnology.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.DocumentSnapshot;

import com.jiswtechnology.R;
import com.jiswtechnology.adapters.ProductAdapter;
import com.jiswtechnology.firebase.FirebaseManager;
import com.jiswtechnology.models.Product;

import java.util.ArrayList;
import java.util.List;

public class CatalogoFragment extends Fragment {

    RecyclerView recyclerProductos;

    ProductAdapter adapter;

    List<Product> listaProductos;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_catalogo,
                container,
                false
        );

        recyclerProductos =
                view.findViewById(R.id.recyclerProductos);

        recyclerProductos.setLayoutManager(
                new LinearLayoutManager(getContext()));

        listaProductos = new ArrayList<>();

        // ADAPTER

        adapter =
                new ProductAdapter(listaProductos);

        recyclerProductos.setAdapter(adapter);

        recyclerProductos.setNestedScrollingEnabled(false);

        recyclerProductos.setHasFixedSize(false);

        // CARGAR PRODUCTOS FIRESTORE

        cargarProductosFirestore();

        return view;
    }

    // ====================================
    // FIRESTORE
    // ====================================

    private void cargarProductosFirestore() {

        FirebaseManager.getProductosCollection()
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {

                    listaProductos.clear();

                    for (DocumentSnapshot document :
                            queryDocumentSnapshots) {

                        Product product =
                                document.toObject(Product.class);

                        if (product != null) {

                            product.setId(document.getId());

                            listaProductos.add(product);
                        }
                    }

                    adapter.notifyDataSetChanged();
                });
    }
}