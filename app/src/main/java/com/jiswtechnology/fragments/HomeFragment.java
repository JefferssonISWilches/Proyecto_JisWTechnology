package com.jiswtechnology.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.jiswtechnology.R;
import com.jiswtechnology.adapters.ProductAdapter;
import com.jiswtechnology.models.Product;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    RecyclerView recyclerView;

    ProductAdapter adapter;

    List<Product> productList;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_home,
                container,
                false
        );

        recyclerView =
                view.findViewById(R.id.recyclerDestacados);

        recyclerView.setLayoutManager(
                new GridLayoutManager(getContext(), 2)
        );



        productList = new ArrayList<>();

        productList.add(
                new Product(
                        "RX 9600",
                        "$2.300.000",
                        "Tarjeta grafica  ideal para gaming 4K y alto rendimiento.",
                        R.drawable.gpu
                )
        );

        productList.add(
                new Product(
                        "Monitor Gamer",
                        "$1.200.000",
                        "Pantalla de alta velocidad con colores vibrantes y frecuencia de actualización superior para una experiencia inmersiva.",
                        R.drawable.monitor
                )
        );

        productList.add(
                new Product(
                        "Teclado RGB",
                        "$350.000",
                        "Teclas mecánicas rápidas con retroiluminación personalizable y máxima durabilidad.",
                        R.drawable.teclado
                )
        );

        productList.add(
                new Product(
                        "Mouse Logitech",
                        "$180.000",
                        "Precisión extrema con iluminación RGB y diseño ergonómico para largas sesiones de juego.",
                        R.drawable.mouse
                )
        );

        productList.add(
                new Product(
                        "Memoria RAM",
                        "$420.000",
                        "Memoria DDR5 RGB de alta velocidad para setups gamer.",
                        R.drawable.ram
                )
        );

        productList.add(
                new Product(
                        "Ryzen 7",
                        "$1.450.000",
                        "Procesador  de alto rendimiento para multitarea y gaming extremo.",
                        R.drawable.procesador
                )
        );

        adapter =
                new ProductAdapter(productList);

        recyclerView.setAdapter(adapter);

        return view;
    }
}