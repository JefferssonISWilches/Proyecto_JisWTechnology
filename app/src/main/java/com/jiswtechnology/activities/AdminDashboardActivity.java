package com.jiswtechnology.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.jiswtechnology.R;
import com.jiswtechnology.fragments.admin.AdminHomeFragment;
import com.jiswtechnology.fragments.admin.AdminProductosFragment;
import com.jiswtechnology.fragments.admin.AdminReportesFragment;
import com.jiswtechnology.fragments.admin.AdminUsuariosFragment;

public class AdminDashboardActivity extends AppCompatActivity {

    BottomNavigationView bottomAdmin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_admin_dashboard);

        bottomAdmin =
                findViewById(R.id.bottomAdmin);

        // FRAGMENT INICIAL

        loadFragment(new AdminHomeFragment());

        // MENU

        bottomAdmin.setOnItemSelectedListener(item -> {

            Fragment fragment = null;

            if (item.getItemId() == R.id.admin_inicio) {

                fragment = new AdminHomeFragment();

            } else if (item.getItemId() == R.id.admin_usuarios) {

                fragment = new AdminUsuariosFragment();

            } else if (item.getItemId() == R.id.admin_productos) {

                fragment = new AdminProductosFragment();

            } else if (item.getItemId() == R.id.admin_reportes) {

                fragment = new AdminReportesFragment();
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
                .replace(R.id.adminContainer, fragment)
                .commit();
    }
}