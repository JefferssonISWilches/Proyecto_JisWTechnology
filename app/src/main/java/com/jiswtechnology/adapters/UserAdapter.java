package com.jiswtechnology.adapters;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.jiswtechnology.R;
import com.jiswtechnology.models.User;

import java.util.List;

public class UserAdapter
        extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {

    Context context;

    List<User> userList;

    public UserAdapter(
            Context context,
            List<User> userList) {

        this.context = context;

        this.userList = userList;
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(
                        R.layout.item_user,
                        parent,
                        false
                );

        return new UserViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull UserViewHolder holder,
            int position) {

        User user = userList.get(position);

        holder.txtNombre.setText(
                user.getNombre());

        holder.txtCorreo.setText(
                user.getCorreo());

        holder.txtRol.setText(
                "Rol: " + user.getRol());

        // EDITAR

        holder.btnEditar.setOnClickListener(v -> {

            mostrarFormularioEditar(
                    user,
                    position
            );
        });

        // ELIMINAR

        holder.btnEliminar.setOnClickListener(v -> {

            userList.remove(position);

            notifyItemRemoved(position);

            notifyItemRangeChanged(
                    position,
                    userList.size());

            Toast.makeText(
                    context,
                    "Usuario eliminado",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }

    @Override
    public int getItemCount() {

        return userList.size();
    }

    // =========================
    // VIEW HOLDER
    // =========================

    public static class UserViewHolder
            extends RecyclerView.ViewHolder {

        TextView txtNombre;
        TextView txtCorreo;
        TextView txtRol;

        MaterialButton btnEditar;
        MaterialButton btnEliminar;

        public UserViewHolder(
                @NonNull View itemView) {

            super(itemView);

            txtNombre =
                    itemView.findViewById(
                            R.id.txtNombreUser);

            txtCorreo =
                    itemView.findViewById(
                            R.id.txtCorreoUser);

            txtRol =
                    itemView.findViewById(
                            R.id.txtRolUser);

            btnEditar =
                    itemView.findViewById(
                            R.id.btnEditarUser);

            btnEliminar =
                    itemView.findViewById(
                            R.id.btnEliminarUser);
        }
    }

    // =========================
    // FORMULARIO EDITAR
    // =========================

    private void mostrarFormularioEditar(
            User user,
            int position) {

        AlertDialog.Builder builder =
                new AlertDialog.Builder(context);

        builder.setTitle("Editar Usuario");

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
                user.getNombre());

        layout.addView(edtNombre);

        // CORREO

        EditText edtCorreo =
                new EditText(context);

        edtCorreo.setHint("Correo");

        edtCorreo.setText(
                user.getCorreo());

        layout.addView(edtCorreo);

        // ROL

        EditText edtRol =
                new EditText(context);

        edtRol.setHint("Rol");

        edtRol.setText(
                user.getRol());

        layout.addView(edtRol);

        // PASSWORD

        EditText edtPassword =
                new EditText(context);

        edtPassword.setHint("Contraseña");

        edtPassword.setText(
                user.getPassword());

        layout.addView(edtPassword);

        builder.setView(layout);

        // GUARDAR

        builder.setPositiveButton(
                "Guardar",
                (dialog, which) -> {

                    user.setNombre(
                            edtNombre
                                    .getText()
                                    .toString());

                    user.setCorreo(
                            edtCorreo
                                    .getText()
                                    .toString());

                    user.setRol(
                            edtRol
                                    .getText()
                                    .toString());

                    user.setPassword(
                            edtPassword
                                    .getText()
                                    .toString());

                    notifyItemChanged(position);

                    Toast.makeText(
                            context,
                            "Usuario actualizado",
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
