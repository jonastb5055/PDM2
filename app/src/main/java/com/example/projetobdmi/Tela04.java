package com.example.projetobdmi;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class Tela04 extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private Toolbar toolbar;
    private ActionBarDrawerToggle toggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela04);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.linear4), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        drawerLayout = findViewById(R.id.iddrawer3);
        navigationView = findViewById(R.id.nv4);
        toolbar = findViewById(R.id.toolbar4);
        setSupportActionBar(toolbar);

        toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar, R.string.open, R.string.close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                int id = menuItem.getItemId();
                drawerLayout.closeDrawers();
                if (id == R.id.idhome) {
                    startActivity(new Intent(Tela04.this, TelaHome.class));
                    finish();
                    return true;
                } else if (id == R.id.idtela02) {
                    startActivity(new Intent(Tela04.this, Tela02.class));
                    finish();
                    return true;
                } else if (id == R.id.idtela03) {
                    startActivity(new Intent(Tela04.this, Tela03.class));
                    finish();
                    return true;
                } else if (id == R.id.idquiz) {
                    startActivity(new Intent(Tela04.this, Quiz.class));
                    finish();
                    return true;
                } else if (id == R.id.idsobre) {
                    return true;
                }
                return false;
            }
        });
    }
}
