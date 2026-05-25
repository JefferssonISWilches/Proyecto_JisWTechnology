package com.jiswtechnology;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import com.jiswtechnology.models.Product;
import com.jiswtechnology.utils.CartManager;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class PaymentActivity extends AppCompatActivity {

    EditText edtNombre,
            edtTarjeta,
            edtFecha,
            edtCVV;

    TextView txtTotalPago;

    MaterialButton btnPagar;

    FirebaseFirestore firestore;

    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_payment);

        // FIREBASE

        firestore =
                FirebaseFirestore.getInstance();

        auth =
                FirebaseAuth.getInstance();

        // COMPONENTES

        edtNombre =
                findViewById(R.id.edtNombreTitular);

        edtTarjeta =
                findViewById(R.id.edtNumeroTarjeta);

        edtFecha =
                findViewById(R.id.edtFecha);

        edtCVV =
                findViewById(R.id.edtCVV);

        txtTotalPago =
                findViewById(R.id.txtTotalPago);

        btnPagar =
                findViewById(R.id.btnPagar);

        calcularTotal();

        // BOTON PAGAR

        btnPagar.setOnClickListener(v -> {

            procesarPago();
        });
    }

    // ====================================
    // PROCESAR PAGO
    // ====================================

    private void procesarPago() {

        String nombre =
                edtNombre.getText().toString();

        String tarjeta =
                edtTarjeta.getText().toString();

        String fecha =
                edtFecha.getText().toString();

        String cvv =
                edtCVV.getText().toString();

        // VALIDACIONES

        if (nombre.isEmpty()
                || tarjeta.isEmpty()
                || fecha.isEmpty()
                || cvv.isEmpty()) {

            Toast.makeText(
                    this,
                    "Completa todos los campos",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        if (tarjeta.length() < 16) {

            Toast.makeText(
                    this,
                    "Tarjeta invalida",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        if (cvv.length() < 3) {

            Toast.makeText(
                    this,
                    "CVV invalido",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        // GUARDAR PEDIDO FIRESTORE

        guardarPedidoFirestore();
    }

    // ====================================
    // FIRESTORE PEDIDO
    // ====================================

    private void guardarPedidoFirestore() {

        FirebaseUser user =
                auth.getCurrentUser();

        if (user == null) {

            Toast.makeText(
                    this,
                    "Usuario no autenticado",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        List<Product> cartItems =
                CartManager.getCartItems();

        int total = 0;

        List<Map<String, Object>> productos =
                new ArrayList<>();

        for (Product product : cartItems) {

            total += product.getSubtotal();

            Map<String, Object> producto =
                    new HashMap<>();

            producto.put(
                    "nombre",
                    product.getNombre());

            producto.put(
                    "precio",
                    product.getPrecio());

            producto.put(
                    "cantidad",
                    product.getCantidad());

            producto.put(
                    "subtotal",
                    product.getSubtotal());

            productos.add(producto);
        }

        // PEDIDO

        Map<String, Object> pedido =
                new HashMap<>();

        pedido.put(
                "usuarioId",
                user.getUid());

        pedido.put(
                "productos",
                productos);

        pedido.put(
                "total",
                total);

        pedido.put(
                "estado",
                "Pagado");

        pedido.put(
                "fecha",
                System.currentTimeMillis());

        firestore.collection("pedidos")
                .add(pedido)
                .addOnSuccessListener(documentReference -> {

                    Toast.makeText(
                            this,
                            "Pago realizado correctamente",
                            Toast.LENGTH_LONG
                    ).show();

                    // LIMPIAR CARRITO

                    CartManager.clearCart();

                    finish();

                }).addOnFailureListener(e -> {

                    Toast.makeText(
                            this,
                            "Error al guardar pedido",
                            Toast.LENGTH_SHORT
                    ).show();
                });
    }

    // ====================================
    // CALCULAR TOTAL
    // ====================================

    private void calcularTotal() {

        List<Product> cartItems =
                CartManager.getCartItems();

        int total = 0;

        for (Product product : cartItems) {

            total += product.getSubtotal();
        }

        txtTotalPago.setText(
                "TOTAL A PAGAR: " +
                        formatPrice(total)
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
}