package com.example.projetobdmi;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;

public class Tela02 extends AppCompatActivity implements MediaPlayer.OnCompletionListener, SeekBar.OnSeekBarChangeListener, Runnable, View.OnClickListener{

    //POO - em java eu posso ter apenas uma heranca mas eu posso ter n interfaces. ^sao todas elas interfaces. nesse caso, estamos usando metodo escutador
    //de evento (esperando alguma acao de toque)

    private Toolbar toolbar;
    private MediaPlayer mediaPlayer;

    private SeekBar seekBar;
    private Handler handler;
    private boolean flag;
    private int musica, indiceLista;
    private Button b;
    private ArrayList<Playlist> lista;
    private CardView card1, card2, card3, card4, card5;
    private TextView textoMusicaSeleciona, placarTempoAtual, placarTempoRestante;
    private ImageView imgPreview, imgNext;
    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private ActionBarDrawerToggle toggle;



    //mediaplayer e uma variavel da classe mediaplayer que tem  como objetivo reproduzir um objeto do tipo mp3 que carrega
    //as propriedades de play pause e stop

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela02);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.linear2), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;



        });
        toolbar = findViewById(R.id.toolbar);
        //atribui a toolbar o "poder" de Actionbar
        setSupportActionBar(toolbar);
        //habilita o botão de voltar
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        seekBar = findViewById(R.id.seekBar);
        seekBar.setOnSeekBarChangeListener(this);
        handler = new Handler();


        //findview e mapeamento fizemos um setsupporttoolbar para fazer nossa toolbar funcionar como actionbar
        //permitiu colocar itens na toolbar o botao de up dando o poder dela de actionbar

        //displayhomeasupenabled e o botaozinho do up

        //handler - onde esta disparando algo em pararelo Oncreate - handler e um paralelo



        musica = R.raw.forrodofarol_quincasmoreira;
        //setei uma musica atravez do raw

        lista = new ArrayList<Playlist>();

        lista.add(new Playlist("DuetoFinal", R.raw.violin));
        lista.add(new Playlist("Tacos", R.raw.tacos));
        lista.add(new Playlist("Aniversario", R.raw.pop));
        lista.add(new Playlist("VsSusie", R.raw.susie));
        lista.add(new Playlist("Tarantula", R.raw.tarantula));
         //instanciei uma lista e adicionei cinco elementos na lista o metodo add eu adiciono na lista

        card1 = findViewById(R.id.card1);
        card1.setOnClickListener(this);
        card2 = findViewById(R.id.card2);
        card2.setOnClickListener(this);
        card3 = findViewById(R.id.card3);
        card3.setOnClickListener(this);
        card4 = findViewById(R.id.card4);
        card4.setOnClickListener(this);
        card5 = findViewById(R.id.card5);
        card5.setOnClickListener(this);
        textoMusicaSeleciona = findViewById(R.id.textView);

        //colocamos os cards para serem tocados


        imgPreview = findViewById(R.id.imageView);
        imgPreview.setOnClickListener(this);
        imgNext = findViewById(R.id.imageView2);
        imgNext.setOnClickListener(this);

        //mapeamos metodo de toque

        placarTempoAtual = findViewById(R.id.textView3);
        placarTempoRestante = findViewById(R.id.textView4);
        placarTempoAtual.setText("00:00");
        placarTempoRestante.setText("-00:00");
        textoMusicaSeleciona.setText("Música Selecionada: " + lista.get(indiceLista).getNome());

        drawerLayout = findViewById(R.id.iddrawer3);
        navigationView = findViewById(R.id.nv2);

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);


        toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar, R.string.open, R.string.close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                int id = menuItem.getItemId();
                drawerLayout.closeDrawers();
                if (id == R.id.idhome) {
                    startActivity(new Intent(Tela02.this, TelaHome.class));
                    finish();
                    return true;
                } else if (id == R.id.idtela02) {
                    return true;
                } else if (id == R.id.idtela03) {
                    startActivity(new Intent(Tela02.this, Tela03.class));
                    finish();
                    return true;
                } else if (id == R.id.idquiz) {
                    startActivity(new Intent(Tela02.this, Quiz.class));
                    finish();
                    return true;
                } else if (id == R.id.idsobre) {
                    startActivity(new Intent(Tela02.this, Tela04.class));
                    finish();
                    return true;
                }
                return false;
            }
        });

    }

    public String formatarTempo(int tempo){
        int totalSegundos = tempo / 1000;
        int minutos = totalSegundos / 60;
        int segundos = totalSegundos % 60;
        return String.format("%02d:%02d", minutos, segundos);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item){
        int id = item.getItemId();
        if (id == android.R.id.home){
            finish();
            return true;
        }
        if (id == R.id.id001){
            play();
            return true;
        }
        if (id == R.id.id002){
            if (mediaPlayer != null && mediaPlayer.isPlaying()){
                mediaPlayer.pause();
            }
            return true;
        }
        if (id == R.id.id003){
            stop();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu){
        MenuInflater menuInflater = getMenuInflater();
        menuInflater.inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public void onCompletion(MediaPlayer mp) {
        handler.removeCallbacks(this);
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
        seekBar.setProgress(0);
        indiceLista++;
        if (indiceLista >= lista.size()) {
            indiceLista = 0;
        }
        textoMusicaSeleciona.setText("Música Selecionada: " + lista.get(indiceLista).getNome());
        play();
    }

    @Override
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        if (fromUser && mediaPlayer != null) {
            int tempoAtual = progress;
            int duracao = mediaPlayer.getDuration();
            int tempoRestante = Math.max(0, duracao - tempoAtual);
            placarTempoAtual.setText(formatarTempo(tempoAtual));
            placarTempoRestante.setText("-" + formatarTempo(tempoRestante));
        }
    }

    @Override
    public void onStartTrackingTouch(SeekBar seekBar) {

    }

    @Override
    public void onStopTrackingTouch(SeekBar seekBar) {
        if (mediaPlayer != null) {
            mediaPlayer.seekTo(seekBar.getProgress());
            int tempoAtual = mediaPlayer.getCurrentPosition();
            int duracao = mediaPlayer.getDuration();
            int tempoRestante = Math.max(0, duracao - tempoAtual);
            placarTempoAtual.setText(formatarTempo(tempoAtual));
            placarTempoRestante.setText("-" + formatarTempo(tempoRestante));
        }
    }

    @Override
    public void run() {
        if (mediaPlayer != null) {
            int tempoAtual = mediaPlayer.getCurrentPosition();
            int duracao = mediaPlayer.getDuration();
            int tempoRestante = Math.max(0, duracao - tempoAtual);

            placarTempoAtual.setText(formatarTempo(tempoAtual));
            placarTempoRestante.setText("-" + formatarTempo(tempoRestante));

            seekBar.setProgress(tempoAtual);

            if (mediaPlayer.isPlaying()) {
                handler.postDelayed(this, 1000);
            }
        }
    }

    @Override
    public void onClick(View v) {
        if (v == card1) {
            indiceLista = 0;
            textoMusicaSeleciona.setText("Música Selecionada: " + lista.get(indiceLista).getNome());
            musica = lista.get(indiceLista).getMusica();
            stop();
            play();
        } else if (v == card2) {
            indiceLista = 1;
            textoMusicaSeleciona.setText("Música Selecionada: " + lista.get(indiceLista).getNome());
            musica = lista.get(indiceLista).getMusica();
            stop();
            play();
        } else if (v == card3) {
            indiceLista = 2;
            textoMusicaSeleciona.setText("Música Selecionada: " + lista.get(indiceLista).getNome());
            musica = lista.get(indiceLista).getMusica();
            stop();
            play();
        } else if (v == card4) {
            indiceLista = 3;
            textoMusicaSeleciona.setText("Música Selecionada: " + lista.get(indiceLista).getNome());
            musica = lista.get(indiceLista).getMusica();
            stop();
            play();
        } else if (v == card5) {
            indiceLista = 4;
            textoMusicaSeleciona.setText("Música Selecionada: " + lista.get(indiceLista).getNome());
            musica = lista.get(indiceLista).getMusica();
            stop();
            play();
        } else if (v == imgPreview) {
            indiceLista--;
            if (indiceLista < 0) {
                indiceLista = lista.size() - 1;
            }
            textoMusicaSeleciona.setText("Música Selecionada: " + lista.get(indiceLista).getNome());
            stop();
            play();
        } else if (v == imgNext) {
            indiceLista++;
            if (indiceLista >= lista.size()) {
                indiceLista = 0;
            }
            textoMusicaSeleciona.setText("Música Selecionada: " + lista.get(indiceLista).getNome());
            stop();
            play();
        }
    }

    public void play() {
        if (mediaPlayer == null) {
            mediaPlayer = MediaPlayer.create(this, lista.get(indiceLista).getMusica());
            toolbar.setTitle(lista.get(indiceLista).getNome());
            int x = indiceLista + 1;
            toolbar.setSubtitle(x + " de " + lista.size());
            mediaPlayer.setOnCompletionListener(this);
            int duracao = mediaPlayer.getDuration();
            seekBar.setMax(duracao);
            placarTempoAtual.setText(formatarTempo(0));
            placarTempoRestante.setText("-" + formatarTempo(duracao));
            handler.post(this);
            mediaPlayer.start();
        } else if (!mediaPlayer.isPlaying()) {
            mediaPlayer.start();
            handler.post(this);
        }
    }

    public void stop() {
        handler.removeCallbacks(this);
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
        seekBar.setProgress(0);
        placarTempoAtual.setText("00:00");
        placarTempoRestante.setText("-00:00");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stop();
    }
}