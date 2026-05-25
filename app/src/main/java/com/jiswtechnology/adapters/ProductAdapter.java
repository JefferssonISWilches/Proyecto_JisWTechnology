package com.jiswtechnology.adapters;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.jiswtechnology.ProductDetailActivity;
import com.jiswtechnology.R;
import com.jiswtechnology.models.Product;
import com.jiswtechnology.utils.CartManager;

import android.net.Uri;

import com.bumptech.glide.Glide;

import java.util.List;

public class ProductAdapter
        extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    List<Product> productList;

    public ProductAdapter(List<Product> productList) {

        this.productList = productList;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_product, parent, false);

        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ProductViewHolder holder,
            int position) {

        Product product = productList.get(position);

        holder.txtNombre.setText(product.getNombre());

        holder.txtPrecio.setText(product.getPrecio());

        Glide.with(holder.itemView.getContext())
                .load(Uri.parse(product.getImagen()))
                .into(holder.imgProducto);

        // ABRIR DETALLE DEL PRODUCTO

        holder.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(
                    v.getContext(),
                    ProductDetailActivity.class
            );

            intent.putExtra(
                    "nombre",
                    product.getNombre()
            );

            intent.putExtra(
                    "precio",
                    product.getPrecio()
            );

            intent.putExtra(
                    "imagen",
                    product.getImagen()
            );

            intent.putExtra(
                    "descripcion",
                    product.getDescripcion()
            );



            v.getContext().startActivity(intent);
        });

        // AGREGAR AL CARRITO

        holder.btnAgregar.setOnClickListener(v -> {

            CartManager.addProduct(product);

            Toast.makeText(
                    v.getContext(),
                    "Producto agregado al carrito",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }

    @Override
    public int getItemCount() {

        return productList.size();
    }

    public static class ProductViewHolder
            extends RecyclerView.ViewHolder {

        ImageView imgProducto;

        TextView txtNombre, txtPrecio;

        MaterialButton btnAgregar;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);

            imgProducto =
                    itemView.findViewById(R.id.imgProducto);

            txtNombre =
                    itemView.findViewById(R.id.txtNombreProducto);

            txtPrecio =
                    itemView.findViewById(R.id.txtPrecioProducto);

            btnAgregar =
                    itemView.findViewById(R.id.btnAgregarCarrito);
        }
    }
}