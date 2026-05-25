package com.jiswtechnology.adapters;

import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.jiswtechnology.R;
import com.jiswtechnology.models.Product;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class CartAdapter
        extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {

    List<Product> cartList;

    OnCartChangeListener listener;

    public interface OnCartChangeListener {

        void onCartUpdated();
    }

    public CartAdapter(
            List<Product> cartList,
            OnCartChangeListener listener) {

        this.cartList = cartList;

        this.listener = listener;
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_cart, parent, false);

        return new CartViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull CartViewHolder holder,
            int position) {

        Product product = cartList.get(position);

        // IMAGEN

        Glide.with(holder.itemView.getContext())
                .load(Uri.parse(product.getImagen()))
                .into(holder.imgCart);

        // DATOS

        holder.txtNombre.setText(product.getNombre());

        holder.txtPrecio.setText(product.getPrecio());

        holder.txtCantidad.setText(
                String.valueOf(product.getCantidad())
        );

        holder.txtSubtotal.setText(
                "Subtotal: " +
                        formatPrice(product.getSubtotal())
        );

        // BOTON +

        holder.btnMas.setOnClickListener(v -> {

            product.aumentarCantidad();

            notifyItemChanged(position);

            listener.onCartUpdated();
        });

        // BOTON -

        holder.btnMenos.setOnClickListener(v -> {

            if (product.getCantidad() > 1) {

                product.disminuirCantidad();

                notifyItemChanged(position);

            } else {

                cartList.remove(position);

                notifyItemRemoved(position);

                notifyItemRangeChanged(
                        position,
                        cartList.size()
                );
            }

            listener.onCartUpdated();
        });
    }

    @Override
    public int getItemCount() {

        return cartList.size();
    }

    // FORMATEAR PRECIOS

    private String formatPrice(int value) {

        NumberFormat format =
                NumberFormat.getCurrencyInstance(
                        new Locale("es", "CO")
                );

        return format.format(value);
    }

    // VIEW HOLDER

    public static class CartViewHolder
            extends RecyclerView.ViewHolder {

        ImageView imgCart;

        TextView txtNombre,
                txtPrecio,
                txtCantidad,
                txtSubtotal;

        ImageButton btnMas,
                btnMenos;

        public CartViewHolder(@NonNull View itemView) {

            super(itemView);

            imgCart =
                    itemView.findViewById(R.id.imgCart);

            txtNombre =
                    itemView.findViewById(R.id.txtCartNombre);

            txtPrecio =
                    itemView.findViewById(R.id.txtCartPrecio);

            txtCantidad =
                    itemView.findViewById(R.id.txtCantidad);

            txtSubtotal =
                    itemView.findViewById(R.id.txtSubtotal);

            btnMas =
                    itemView.findViewById(R.id.btnMas);

            btnMenos =
                    itemView.findViewById(R.id.btnMenos);
        }
    }
}