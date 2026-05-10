package com.jiswtechnology.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.jiswtechnology.PaymentActivity;
import com.jiswtechnology.R;
import com.jiswtechnology.adapters.CartAdapter;
import com.jiswtechnology.models.Product;
import com.jiswtechnology.utils.CartManager;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class CarritoFragment extends Fragment
        implements CartAdapter.OnCartChangeListener {

    RecyclerView recyclerCart;

    TextView txtTotal;

    MaterialButton btnIrPago;

    CartAdapter adapter;

    List<Product> cartList;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_carrito,
                container,
                false
        );

        recyclerCart =
                view.findViewById(R.id.recyclerCart);

        txtTotal =
                view.findViewById(R.id.txtTotal);

        btnIrPago =
                view.findViewById(R.id.btnIrPago);

        recyclerCart.setLayoutManager(
                new LinearLayoutManager(getContext())
        );

        cartList = CartManager.getCartItems();

        adapter = new CartAdapter(
                cartList,
                this
        );

        recyclerCart.setAdapter(adapter);

        calcularTotal();

        // IR A PASARELA DE PAGO

        btnIrPago.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            getContext(),
                            PaymentActivity.class
                    );

            startActivity(intent);
        });

        return view;
    }

    // CALCULAR TOTAL

    private void calcularTotal() {

        int total = 0;

        for (Product product : cartList) {

            total += product.getSubtotal();
        }

        txtTotal.setText(
                "TOTAL: " + formatPrice(total)
        );
    }

    // FORMATEAR PRECIO

    private String formatPrice(int value) {

        NumberFormat format =
                NumberFormat.getCurrencyInstance(
                        new Locale("es", "CO")
                );

        return format.format(value);
    }

    // ACTUALIZAR CARRITO

    @Override
    public void onCartUpdated() {

        calcularTotal();
    }
}