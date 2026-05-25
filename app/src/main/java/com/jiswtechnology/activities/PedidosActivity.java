package com.jiswtechnology.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import com.jiswtechnology.R;
import com.jiswtechnology.adapters.PedidosAdapter;
import com.jiswtechnology.firebase.FirebaseManager;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class PedidosActivity extends AppCompatActivity {

    RecyclerView recyclerPedidos;

    TextView txtSinPedidos;

    List<String> pedidosList;

    PedidosAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_pedidos);

        recyclerPedidos =
                findViewById(R.id.recyclerPedidos);

        txtSinPedidos =
                findViewById(R.id.txtSinPedidos);

        recyclerPedidos.setLayoutManager(
                new LinearLayoutManager(this)
        );

        pedidosList = new ArrayList<>();

        adapter =
                new PedidosAdapter(pedidosList);

        recyclerPedidos.setAdapter(adapter);

        cargarPedidos();
    }

    // ====================================
    // CARGAR PEDIDOS
    // ====================================

    private void cargarPedidos() {

        FirebaseUser user =
                FirebaseAuth.getInstance()
                        .getCurrentUser();

        if (user == null) {

            return;
        }

        FirebaseManager.getPedidosCollection()
                .whereEqualTo(
                        "usuarioId",
                        user.getUid()
                )
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {

                    pedidosList.clear();

                    for (QueryDocumentSnapshot document :
                            queryDocumentSnapshots) {

                        Long total =
                                document.getLong("total");

                        String estado =
                                document.getString("estado");

                        Long fecha =
                                document.getLong("fecha");

                        String fechaFormateada =
                                new SimpleDateFormat(
                                        "dd/MM/yyyy HH:mm",
                                        Locale.getDefault()
                                ).format(new Date(fecha));

                        String pedido =
                                "Estado: " + estado
                                        + "\nTotal: $" + total
                                        + "\nFecha: " + fechaFormateada;

                        pedidosList.add(pedido);
                    }

                    adapter.notifyDataSetChanged();

                    if (pedidosList.isEmpty()) {

                        txtSinPedidos.setVisibility(View.VISIBLE);

                    } else {

                        txtSinPedidos.setVisibility(View.GONE);
                    }
                });
    }
}