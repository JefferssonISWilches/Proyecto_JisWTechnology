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

import com.google.firebase.firestore.DocumentSnapshot;

import com.jiswtechnology.R;
import com.jiswtechnology.adapters.ProductAdapter;
import com.jiswtechnology.firebase.FirebaseManager;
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

        // ADAPTER

        adapter =
                new ProductAdapter(productList);

        recyclerView.setAdapter(adapter);

        // CARGAR FIRESTORE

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
}