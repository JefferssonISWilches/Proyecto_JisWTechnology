package com.jiswtechnology.fragments;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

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

    // GPS

    FusedLocationProviderClient fusedLocationClient;

    ActivityResultLauncher<String> permissionLauncher;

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

        // GPS

        fusedLocationClient =
                LocationServices.getFusedLocationProviderClient(
                        requireActivity());

        permissionLauncher =
                registerForActivityResult(
                        new ActivityResultContracts.RequestPermission(),
                        isGranted -> {

                            if (isGranted) {

                                obtenerUbicacion();

                            } else {

                                Toast.makeText(
                                        getContext(),
                                        "Permiso GPS denegado",
                                        Toast.LENGTH_SHORT
                                ).show();
                            }
                        });

        solicitarPermisoGPS();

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

    // ====================================
    // GPS
    // ====================================

    private void solicitarPermisoGPS() {

        if (ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) {

            obtenerUbicacion();

        } else {

            permissionLauncher.launch(
                    Manifest.permission.ACCESS_FINE_LOCATION);
        }
    }

    private void obtenerUbicacion() {

        if (ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            return;
        }

        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(location -> {

                    if (location != null) {

                        mostrarUbicacion(location);

                    } else {

                        Toast.makeText(
                                getContext(),
                                "No se pudo obtener ubicación",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                });
    }

    private void mostrarUbicacion(Location location) {

        double latitud =
                location.getLatitude();

        double longitud =
                location.getLongitude();

        Toast.makeText(
                getContext(),
                "Ubicación:\nLat: "
                        + latitud
                        + "\nLng: "
                        + longitud,
                Toast.LENGTH_LONG
        ).show();
    }

    // ====================================
    // CALCULAR TOTAL
    // ====================================

    private void calcularTotal() {

        int total = 0;

        for (Product product : cartList) {

            total += product.getSubtotal();
        }

        txtTotal.setText(
                "TOTAL: " + formatPrice(total)
        );
    }

    // ====================================
    // FORMATEAR PRECIO
    // ====================================

    private String formatPrice(int value) {

        NumberFormat format =
                NumberFormat.getCurrencyInstance(
                        new Locale("es", "CO")
                );

        return format.format(value);
    }

    // ====================================
    // ACTUALIZAR CARRITO
    // ====================================

    @Override
    public void onCartUpdated() {

        calcularTotal();
    }
}