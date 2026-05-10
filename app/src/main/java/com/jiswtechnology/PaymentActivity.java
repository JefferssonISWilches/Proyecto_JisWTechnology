package com.jiswtechnology;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.jiswtechnology.models.Product;
import com.jiswtechnology.utils.CartManager;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class PaymentActivity extends AppCompatActivity {

    EditText edtNombre,
            edtTarjeta,
            edtFecha,
            edtCVV;

    TextView txtTotalPago;

    MaterialButton btnPagar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_payment);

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

        btnPagar.setOnClickListener(v -> {

            String nombre =
                    edtNombre.getText().toString();

            String tarjeta =
                    edtTarjeta.getText().toString();

            String fecha =
                    edtFecha.getText().toString();

            String cvv =
                    edtCVV.getText().toString();

            // VALIDACIONES

            if (nombre.isEmpty() ||
                    tarjeta.isEmpty() ||
                    fecha.isEmpty() ||
                    cvv.isEmpty()) {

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

            // PAGO EXITOSO

            Toast.makeText(
                    this,
                    "Pago realizado correctamente",
                    Toast.LENGTH_LONG
            ).show();

            CartManager.clearCart();

            finish();
        });
    }

    // CALCULAR TOTAL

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

    // FORMATEAR PRECIO

    private String formatPrice(int value) {

        NumberFormat format =
                NumberFormat.getCurrencyInstance(
                        new Locale("es", "CO")
                );

        return format.format(value);
    }
}