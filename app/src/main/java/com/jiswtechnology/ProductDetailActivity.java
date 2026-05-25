package com.jiswtechnology;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.jiswtechnology.models.Product;
import com.jiswtechnology.utils.CartManager;

public class ProductDetailActivity extends AppCompatActivity {

    ImageView imgProducto;

    TextView txtNombre,
            txtPrecio,
            txtDescripcion;

    MaterialButton btnAgregar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_product_detail);

        imgProducto =
                findViewById(R.id.imgDetalleProducto);

        txtNombre =
                findViewById(R.id.txtDetalleNombre);

        txtPrecio =
                findViewById(R.id.txtDetallePrecio);

        txtDescripcion =
                findViewById(R.id.txtDetalleDescripcion);

        btnAgregar =
                findViewById(R.id.btnAgregarDetalle);

        // RECIBIR DATOS

        String nombre =
                getIntent().getStringExtra("nombre");

        String precio =
                getIntent().getStringExtra("precio");

        String descripcion =
                getIntent().getStringExtra("descripcion");

        int imagen =
                getIntent().getIntExtra("imagen", 0);

        // MOSTRAR DATOS

        imgProducto.setImageResource(imagen);

        txtNombre.setText(nombre);

        txtPrecio.setText(precio);

        txtDescripcion.setText(descripcion);

        // AGREGAR AL CARRITO

        btnAgregar.setOnClickListener(v -> {

            Product product =
                    new Product(
                            "1",
                            nombre,
                            precio,
                            descripcion,
                            "android.resource://com.jiswtechnology/" + imagen
                    );

            CartManager.addProduct(product);

            finish();
        });
    }
}