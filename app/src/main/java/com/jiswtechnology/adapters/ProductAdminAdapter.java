package com.jiswtechnology.adapters;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.jiswtechnology.R;
import com.jiswtechnology.models.Product;

import java.util.List;

public class ProductAdminAdapter
        extends RecyclerView.Adapter<ProductAdminAdapter.ProductViewHolder> {

    Context context;

    List<Product> productList;

    public ProductAdminAdapter(
            Context context,
            List<Product> productList) {

        this.context = context;

        this.productList = productList;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(
                        R.layout.item_product_admin,
                        parent,
                        false
                );

        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ProductViewHolder holder,
            int position) {

        Product product =
                productList.get(position);

        holder.txtNombre.setText(
                product.getNombre());

        holder.txtPrecio.setText(
                product.getPrecio());

        holder.txtDescripcion.setText(
                product.getDescripcion());

        holder.imgProducto.setImageResource(
                product.getImagen());

        // EDITAR

        holder.btnEditar.setOnClickListener(v -> {

            mostrarFormularioEditar(
                    product,
                    position
            );
        });

        // ELIMINAR

        holder.btnEliminar.setOnClickListener(v -> {

            productList.remove(position);

            notifyItemRemoved(position);

            notifyItemRangeChanged(
                    position,
                    productList.size());

            Toast.makeText(
                    context,
                    "Producto eliminado",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }

    @Override
    public int getItemCount() {

        return productList.size();
    }

    // =========================
    // VIEW HOLDER
    // =========================

    public static class ProductViewHolder
            extends RecyclerView.ViewHolder {

        ImageView imgProducto;

        TextView txtNombre;
        TextView txtPrecio;
        TextView txtDescripcion;

        MaterialButton btnEditar;
        MaterialButton btnEliminar;

        public ProductViewHolder(
                @NonNull View itemView) {

            super(itemView);

            imgProducto =
                    itemView.findViewById(
                            R.id.imgProductoAdmin);

            txtNombre =
                    itemView.findViewById(
                            R.id.txtNombreProductoAdmin);

            txtPrecio =
                    itemView.findViewById(
                            R.id.txtPrecioProductoAdmin);

            txtDescripcion =
                    itemView.findViewById(
                            R.id.txtDescripcionProductoAdmin);

            btnEditar =
                    itemView.findViewById(
                            R.id.btnEditarProductoAdmin);

            btnEliminar =
                    itemView.findViewById(
                            R.id.btnEliminarProductoAdmin);
        }
    }

    // =========================
    // FORMULARIO EDITAR
    // =========================

    private void mostrarFormularioEditar(
            Product product,
            int position) {

        AlertDialog.Builder builder =
                new AlertDialog.Builder(context);

        builder.setTitle("Editar Producto");

        LinearLayout layout =
                new LinearLayout(context);

        layout.setOrientation(
                LinearLayout.VERTICAL);

        layout.setPadding(
                40,
                30,
                40,
                10
        );

        // NOMBRE

        EditText edtNombre =
                new EditText(context);

        edtNombre.setHint("Nombre");

        edtNombre.setText(
                product.getNombre());

        layout.addView(edtNombre);

        // PRECIO

        EditText edtPrecio =
                new EditText(context);

        edtPrecio.setHint("Precio");

        edtPrecio.setText(
                product.getPrecio());

        layout.addView(edtPrecio);

        // DESCRIPCION

        EditText edtDescripcion =
                new EditText(context);

        edtDescripcion.setHint("Descripcion");

        edtDescripcion.setText(
                product.getDescripcion());

        layout.addView(edtDescripcion);

        // SPINNER IMAGEN

        Spinner spinnerImagen =
                new Spinner(context);

        String[] imagenes = {
                "RTX 4070",
                "Intel i9",
                "RAM",
                "SSD"
        };

        ArrayAdapter<String> spinnerAdapter =
                new ArrayAdapter<>(
                        context,
                        android.R.layout.simple_spinner_dropdown_item,
                        imagenes
                );

        spinnerImagen.setAdapter(spinnerAdapter);

        layout.addView(spinnerImagen);

        builder.setView(layout);

        // GUARDAR

        builder.setPositiveButton(
                "Guardar",
                (dialog, which) -> {

                    product.setNombre(
                            edtNombre
                                    .getText()
                                    .toString());

                    product.setPrecio(
                            edtPrecio
                                    .getText()
                                    .toString());

                    product.setDescripcion(
                            edtDescripcion
                                    .getText()
                                    .toString());

                    // CAMBIAR IMAGEN

                    int imagenSeleccionada =
                            spinnerImagen.getSelectedItemPosition();

                    switch (imagenSeleccionada) {

                        case 0:
                            product.setImagen(
                                    R.drawable.rtx4070);
                            break;

                        case 1:
                            product.setImagen(
                                    R.drawable.i9);
                            break;

                        case 2:
                            product.setImagen(
                                    R.drawable.ram);
                            break;

                        case 3:
                            product.setImagen(
                                    R.drawable.ssd);
                            break;
                    }

                    notifyItemChanged(position);

                    Toast.makeText(
                            context,
                            "Producto actualizado",
                            Toast.LENGTH_SHORT
                    ).show();
                });

        // CANCELAR

        builder.setNegativeButton(
                "Cancelar",
                null);

        builder.show();
    }
}