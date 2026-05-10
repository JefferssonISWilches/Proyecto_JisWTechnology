package com.jiswtechnology.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.jiswtechnology.R;
import com.jiswtechnology.fragments.seller.SellerHomeFragment;
import com.jiswtechnology.fragments.seller.SellerPedidosFragment;
import com.jiswtechnology.fragments.seller.SellerPerfilFragment;
import com.jiswtechnology.fragments.seller.SellerProductosFragment;

public class SellerDashboardActivity
        extends AppCompatActivity {

    BottomNavigationView bottomSeller;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(
                R.layout.activity_seller_dashboard);

        bottomSeller =
                findViewById(R.id.bottomSeller);

        // FRAGMENT INICIAL

        loadFragment(
                new SellerHomeFragment());

        // MENU

        bottomSeller.setOnItemSelectedListener(item -> {

            Fragment fragment = null;

            if (item.getItemId() == R.id.seller_inicio) {

                fragment =
                        new SellerHomeFragment();

            } else if (item.getItemId()
                    == R.id.seller_productos) {

                fragment =
                        new SellerProductosFragment();

            } else if (item.getItemId()
                    == R.id.seller_pedidos) {

                fragment =
                        new SellerPedidosFragment();

            } else if (item.getItemId()
                    == R.id.seller_perfil) {

                fragment =
                        new SellerPerfilFragment();
            }

            if (fragment != null) {

                loadFragment(fragment);
            }

            return true;
        });
    }

    private void loadFragment(Fragment fragment) {

        getSupportFragmentManager()
                .beginTransaction()
                .replace(
                        R.id.sellerContainer,
                        fragment
                )
                .commit();
    }
}