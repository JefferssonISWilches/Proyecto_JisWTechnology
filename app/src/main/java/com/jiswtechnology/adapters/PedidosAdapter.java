package com.jiswtechnology.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.jiswtechnology.R;

import java.util.List;

public class PedidosAdapter
        extends RecyclerView.Adapter<PedidosAdapter.PedidoViewHolder> {

    List<String> pedidosList;

    public PedidosAdapter(List<String> pedidosList) {

        this.pedidosList = pedidosList;
    }

    @NonNull
    @Override
    public PedidoViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view =
                LayoutInflater.from(parent.getContext())
                        .inflate(
                                R.layout.item_pedido,
                                parent,
                                false
                        );

        return new PedidoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull PedidoViewHolder holder,
            int position) {

        holder.txtPedido.setText(
                pedidosList.get(position)
        );
    }

    @Override
    public int getItemCount() {

        return pedidosList.size();
    }

    // VIEW HOLDER

    public static class PedidoViewHolder
            extends RecyclerView.ViewHolder {

        TextView txtPedido;

        public PedidoViewHolder(
                @NonNull View itemView) {

            super(itemView);

            txtPedido =
                    itemView.findViewById(R.id.txtPedido);
        }
    }
}