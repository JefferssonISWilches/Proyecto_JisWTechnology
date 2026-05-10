package com.jiswtechnology.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.jiswtechnology.R;
import com.jiswtechnology.fragments.CarritoFragment;
import com.jiswtechnology.fragments.CatalogoFragment;
import com.jiswtechnology.fragments.HomeFragment;
import com.jiswtechnology.fragments.PerfilFragment;

public class MainActivity extends AppCompatActivity {

    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        bottomNavigationView =
                findViewById(R.id.bottomNavigation);

        // FRAGMENT INICIAL

        loadFragment(new HomeFragment());

        // MENU INFERIOR

        bottomNavigationView.setOnItemSelectedListener(item -> {

            Fragment fragment = null;

            if (item.getItemId() == R.id.nav_home) {

                fragment = new HomeFragment();

            } else if (item.getItemId() == R.id.nav_catalogo) {

                fragment = new CatalogoFragment();

            } else if (item.getItemId() == R.id.nav_carrito) {

                fragment = new CarritoFragment();

            } else if (item.getItemId() == R.id.nav_perfil) {

                fragment = new PerfilFragment();
            }

            if (fragment != null) {

                loadFragment(fragment);
            }

            return true;
        });
    }

    // CAMBIAR FRAGMENTS

    private void loadFragment(Fragment fragment) {

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.frameContainer, fragment)
                .commit();
    }
}