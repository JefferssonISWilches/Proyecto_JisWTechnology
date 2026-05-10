package com.jiswtechnology.activities;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;

import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import com.google.android.material.navigation.NavigationView;
import com.google.android.material.appbar.MaterialToolbar;

import com.jiswtechnology.R;
import com.jiswtechnology.fragments.AdminDashboardFragment;
import com.jiswtechnology.fragments.AdminProductosFragment;
import com.jiswtechnology.fragments.AdminReportesFragment;
import com.jiswtechnology.fragments.AdminUsuariosFragment;

public class AdminActivity extends AppCompatActivity {

    DrawerLayout drawerLayout;

    NavigationView navigationView;

    MaterialToolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        drawerLayout =
                findViewById(R.id.drawerLayout);

        navigationView =
                findViewById(R.id.navigationView);

        toolbar =
                findViewById(R.id.toolbarAdmin);

        ActionBarDrawerToggle toggle =
                new ActionBarDrawerToggle(
                        this,
                        drawerLayout,
                        toolbar,
                        R.string.app_name,
                        R.string.app_name
                );

        drawerLayout.addDrawerListener(toggle);

        toggle.syncState();

        loadFragment(new AdminDashboardFragment());

        navigationView.setNavigationItemSelectedListener(item -> {

            Fragment fragment = null;

            if (item.getItemId() == R.id.nav_dashboard) {

                fragment = new AdminDashboardFragment();
            }

            else if (item.getItemId() == R.id.nav_usuarios) {

                fragment = new AdminUsuariosFragment();
            }

            else if (item.getItemId() == R.id.nav_productos) {

                fragment = new AdminProductosFragment();
            }

            else if (item.getItemId() == R.id.nav_reportes) {

                fragment = new AdminReportesFragment();
            }

            if (fragment != null) {

                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.adminContainer, fragment)
                        .commit();
            }

            drawerLayout.closeDrawers();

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