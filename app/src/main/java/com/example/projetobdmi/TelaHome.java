package com.example.projetobdmi;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;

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

public class TelaHome extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private NavigationView nagivationView;
    private Toolbar toolbar;
    private ActionBarDrawerToggle toggle;

    private Button btnHomeQuiz, btnHomeMusica, btnHomeSlides, btnHomeSobre;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela_home);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.idlinear), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        drawerLayout = findViewById(R.id.iddrawer3);
        nagivationView = findViewById(R.id.idnavigation);
        toolbar = findViewById(R.id.toolbar2);
        setSupportActionBar(toolbar);

        toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar, R.string.open, R.string.close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        nagivationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                int id = menuItem.getItemId();
                drawerLayout.closeDrawers();
                if (id == R.id.idhome) {
                    return true;
                } else if (id == R.id.idtela02) {
                    startActivity(new Intent(TelaHome.this, Tela02.class));
                    return true;
                } else if (id == R.id.idtela03) {
                    startActivity(new Intent(TelaHome.this, Tela03.class));
                    return true;
                } else if (id == R.id.idquiz) {
                    startActivity(new Intent(TelaHome.this, Quiz.class));
                    return true;
                } else if (id == R.id.idsobre) {
                    startActivity(new Intent(TelaHome.this, Tela04.class));
                    return true;
                }
                return false;
            }
        });

        btnHomeQuiz = findViewById(R.id.btnHomeQuiz);
        btnHomeMusica = findViewById(R.id.btnHomeMusica);
        btnHomeSlides = findViewById(R.id.btnHomeSlides);
        btnHomeSobre = findViewById(R.id.btnHomeSobre);

        btnHomeQuiz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(TelaHome.this, Quiz.class));
            }
        });

        btnHomeMusica.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(TelaHome.this, Tela02.class));
            }
        });

        btnHomeSlides.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(TelaHome.this, Tela03.class));
            }
        });

        btnHomeSobre.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(TelaHome.this, Tela04.class));
            }
        });
    }
}
