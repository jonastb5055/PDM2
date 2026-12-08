package com.example.projetobdmi;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;

public class Tela03 extends AppCompatActivity implements View.OnClickListener{
    private ViewPager2 viewPager;
    private ArrayList<Slide> lista;
    private Button button;
    private TextView texto;
    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private ActionBarDrawerToggle toggle;
    private Toolbar toolbar;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela03);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.linear3), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        toolbar = findViewById(R.id.toolbar3);
        setSupportActionBar(toolbar);
        drawerLayout = findViewById(R.id.iddrawer3);
        navigationView = findViewById(R.id.nv3);

        toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar, R.string.open, R.string.close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                int id = menuItem.getItemId();
                drawerLayout.closeDrawers();
                if (id == R.id.idhome) {
                    startActivity(new Intent(Tela03.this, TelaHome.class));
                    finish();
                    return true;
                } else if (id == R.id.idtela02) {
                    startActivity(new Intent(Tela03.this, Tela02.class));
                    finish();
                    return true;
                } else if (id == R.id.idtela03) {
                    return true;
                } else if (id == R.id.idquiz) {
                    startActivity(new Intent(Tela03.this, Quiz.class));
                    finish();
                    return true;
                } else if (id == R.id.idsobre) {
                    startActivity(new Intent(Tela03.this, Tela04.class));
                    finish();
                    return true;
                }
                return false;
            }
        });

        texto = findViewById(R.id.textView5);
        viewPager = findViewById(R.id.viewpager);
        lista = new ArrayList<Slide>();
        lista.add(new Slide("foca debaixo da água", R.drawable.msl, "Focas são mamíferos da família dos focídeos, super-família dos pinípedes, adaptadas à vida marinha."));
        lista.add(new Slide("foca fazendo a 'pose banana'", R.drawable.banana, "O corpo de uma foca é hidrodinâmico, semelhante a um torpedo, com os membros posteriores e anteriores em forma de nadadeira."));
        lista.add(new Slide("jovem foca dormindo", R.drawable.sleep, "Outro detalhe interessante é que as focas não possuem orelhas, o que as distingue da família Otariidae (leões-marinhos)."));
        lista.add(new Slide("foca acordando", R.drawable.wok, "Todas essas características fazem, das focas, excelentes nadadoras."));
        lista.add(new Slide("filhote de foca feliz", R.drawable.bzb, " Em contrapartida, as focas não têm habilidade em terra firme, sendo presas fáceis para ursos-polares e caçadores, uma vez que se locomovem a partir de movimentos e flexões que a permitem ganhar velocidade para deslizar em meio terrestre. "));

        SlideAdapter adapter = new SlideAdapter(lista, texto);

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                texto.setText(lista.get(position).getTexto());
            }
        });

        viewPager.setAdapter(adapter);




        button = findViewById(R.id.button);
        button.setOnClickListener(this);

        };

    @Override
    public void onClick(View v) {
        if(v == button){
            startActivity(new Intent(this, MainActivity.class));
        }
    }

}

