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

import com.jiswtechnology.R;
import com.jiswtechnology.adapters.ProductAdapter;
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

        listaProductos.add(new Product(
                "RTX 4070 SUPER",
                "$3.499.900",
                "Potencia gráfica de última generación para juegos en ultra calidad y rendimiento extremo.",
                R.drawable.gpu
        ));

        listaProductos.add(new Product(
                "Intel Core i9",
                "$2.799.900",
                "Procesador de alto nivel con velocidad superior para multitarea y gaming profesional.",
                R.drawable.procesador
        ));

        listaProductos.add(new Product(
                "Memoria RAM RGB 32GB",
                "$699.900",
                "Rendimiento veloz con iluminación personalizable para setups gamer espectaculares.",
                R.drawable.ram
        ));

        listaProductos.add(new Product(
                "SSD Kingston 1TB",
                "$399.900",
                "Almacenamiento ultrarrápido y confiable para cargar juegos y programas en segundos.",
                R.drawable.ssd
        ));

        adapter = new ProductAdapter(listaProductos);

        recyclerProductos.setAdapter(adapter);
        recyclerProductos.setNestedScrollingEnabled(false);
        recyclerProductos.setHasFixedSize(false);
        return view;
    }
}