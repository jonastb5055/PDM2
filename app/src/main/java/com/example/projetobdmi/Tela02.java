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

        //mapeamos textview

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

                if(menuItem.getItemId() == R.id.idhome){
                    drawerLayout.closeDrawers();
                    startActivity(new Intent(Tela02.this, TelaHome.class));

                    return true;
                }
                if(menuItem.getItemId() == R.id.idtela02){
                    drawerLayout.closeDrawers();

                    return true;
                }
                if(menuItem.getItemId() == R.id.idtela03){
                    drawerLayout.closeDrawers();
                    startActivity(new Intent(Tela02.this, Tela03.class));

                    return true;
                }


                return false;
            }
        });

    }

    public String formatarTempo(int tempo){
        int segundos = tempo/1000;
        int minutos = tempo/60;
        segundos = segundos%60;
        String tempoFormatado = String.format("%02d:%02d", minutos, segundos);
        return tempoFormatado;

        //esse metodo formatar tempo vai receber como parametro de entrada
        //um tempo em milisegundos e coloca uma string formatado em segundos minutos

    }




    public boolean onOptionsItemSelected(MenuItem item){

        //trata das acoes do menu overflow que e o menu que aparece na toolbar

        int id = item.getItemId();
        if (id == android.R.id.home){
            finish();
            //vai pra home

        }
        if(id == R.id.id001);{
            play();
            //chamando metodo play
        }
        if(id == R.id.id003){
           stop();
        }
        if(id == R.id.id002){
            //mediaplayer se nao for nula
            //da pause
            if(mediaPlayer!=null && mediaPlayer.isPlaying()){
                mediaPlayer.pause();
            }
        }
        return false;

    }
    public boolean onCreateOptionsMenu(Menu menu){

        //menu que infla os icones na actionbar metodo inflate menumenumenu
        //înfla na toolbar os icones que vao aparecer

        MenuInflater menuInflater = getMenuInflater();
        menuInflater.inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public void onCompletion(MediaPlayer mp) {

        //e chamado quando a musica termina quando o mediaplayer termina de tocar totalmente a musica ele chama o
        //on completion

        handler.removeCallbacks(this);
        //handler fica atualizando a seekbar a cada um segundo
        mediaPlayer.release();
        //libero o recurso libero memoria
        mediaPlayer = null;
        //joga pra nulo
        seekBar.setProgress(0);
        indiceLista++;
        //aumenta o indicedalista pra ir pra proxima
        if(indiceLista>=lista.size()){
            indiceLista=0;
            //lista circular, quando for pro final da lista vai pra primeira musica
        }
        textoMusicaSeleciona.setText("Música Selecionado: "+lista.get(indiceLista).getNome());
        stop();

        play();



    }

    @Override
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {

    }

    @Override
    public void onStartTrackingTouch(SeekBar seekBar) {

    }

    @Override
    public void onStopTrackingTouch(SeekBar seekBar) {
        if(mediaPlayer!=null){
            mediaPlayer.seekTo(seekBar.getProgress());
           //botar a seekbar onde colocar
        }

    }

    @Override
    public void run() {



        if(mediaPlayer!= null){

            //atualiza o placar

            int tempoAtual = mediaPlayer.getCurrentPosition();
            int duracao = mediaPlayer.getDuration();
            int tempoRestante = duracao - tempoAtual;
            placarTempoAtual.setText(formatarTempo(tempoAtual));
            placarTempoRestante.setText("-"+formatarTempo(tempoRestante));

            //seta o progresso na seekbar baseado na mediaplayer


            seekBar.setProgress(mediaPlayer.getCurrentPosition());

            //faz a retrochamada a cada um segundo (1000 milisegundos)
            handler.postDelayed(this, 1000);
        }

    }

    @Override
    public void onClick(View v) {

        //um if pra cada card com um indicedalista e ao ser tocado altera o nome da musica e atribui a musica

        if(v == card1)
        {
            indiceLista = 0;
            textoMusicaSeleciona.setText(lista.get(indiceLista).getNome());
            musica = lista.get(indiceLista).getMusica();


        }
        if(v == card2)
        {
            indiceLista = 1;
            textoMusicaSeleciona.setText(lista.get(indiceLista).getNome());
            musica = lista.get(indiceLista).getMusica();

        }if(v == card3)
        {
            indiceLista = 2;
            textoMusicaSeleciona.setText(lista.get(indiceLista).getNome());
            musica = lista.get(indiceLista).getMusica();

        }if(v == card4)
        {
            indiceLista = 3;
            textoMusicaSeleciona.setText(lista.get(indiceLista).getNome());
            musica = lista.get(indiceLista).getMusica();

        }if(v == card5)
        {
            indiceLista = 4;
            textoMusicaSeleciona.setText(lista.get(indiceLista).getNome());
            musica = lista.get(indiceLista).getMusica();

        }
        if(v == imgPreview){
            indiceLista--;
            if(indiceLista<0){
                indiceLista = lista.size()-1;
            }
            textoMusicaSeleciona.setText("Música Selecionado: "+lista.get(indiceLista).getNome());
            stop();
            play();
        }

        if(v == imgNext){
            indiceLista++;
            if(indiceLista>=lista.size()){
                indiceLista=0;
            }
            textoMusicaSeleciona.setText("Música Selecionado: "+lista.get(indiceLista).getNome());
            stop();
            play();
        }

    }

    public void play(){

        //sao metodos que a gente criou pra ser chamado toda hora
        //cria musica
        //seta o titulo
        //1 de 5 2 de 5

        if(mediaPlayer == null){
            mediaPlayer = MediaPlayer.create(this, lista.get(indiceLista).getMusica());
            //textoMusicaTocando.setText("Música Tocando:"+lista.get(indiceLista).getNome());
            toolbar.setTitle(lista.get(indiceLista).getNome());
            int x = indiceLista;
            x++;
            toolbar.setSubtitle(Integer.toString(x)+" de "+Integer.toString(lista.size()));
            mediaPlayer.setOnCompletionListener(this);
            //escutador de evento da musica
            seekBar.setMax(mediaPlayer.getDuration());
            //seta a seekbar pelo tamanho da musica
            handler.post(this);
            //chama o run pra atualizar a seekbar
            mediaPlayer.start();
            //chama a musica

        }else if(mediaPlayer.isPlaying()){
            mediaPlayer.start();
            handler.post(this);
        }
    }

    public void  stop(){
        //ele verifica se ta nulo
        //depois da um stop da um release depois ele aponta pra nulo
        if(mediaPlayer != null){
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}





//222