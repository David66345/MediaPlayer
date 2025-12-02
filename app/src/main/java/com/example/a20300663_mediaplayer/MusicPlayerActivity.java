package com.example.a20300663_mediaplayer;

import androidx.appcompat.app.AppCompatActivity;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;

import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

public class MusicPlayerActivity extends AppCompatActivity {

    TextView tituloTV, tiempo, tiempoTotal;
    SeekBar seekBar;
    ImageView pauseBoton, nextBoton, previousBoton, musicFoto;
    ArrayList<AudioModel> songsList;
    AudioModel currentSong;
    MediaPlayer mediaPlayer = MiMediaPlayer.getInstance();
    int x=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_music_player);

        tituloTV = findViewById(R.id.titulo_cancion);
        tiempo = findViewById(R.id.tiempo);
        tiempoTotal = findViewById(R.id.tiempo_total);
        seekBar = findViewById(R.id.seek_bar);
        pauseBoton = findViewById(R.id.pause);
        nextBoton = findViewById(R.id.next);
        previousBoton = findViewById(R.id.previous);
        musicFoto = findViewById(R.id.imagen_cancion);

        songsList = (ArrayList<AudioModel>) getIntent().getSerializableExtra("LIST");

        setResourcesWithMusic();

        MusicPlayerActivity.this.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if(mediaPlayer != null){
                    seekBar.setProgress(mediaPlayer.getCurrentPosition());
                    tiempo.setText(convertToMMSS(mediaPlayer.getCurrentPosition()+""));

                    if(mediaPlayer.isPlaying()){
                        pauseBoton.setImageResource(R.drawable.baseline_pause_circle_outline_24);
                        musicFoto.setRotation(x++);
                    }else{
                        pauseBoton.setImageResource(R.drawable.baseline_play_circle_outline_24);
                        musicFoto.setRotation(0);
                    }
                }
                new Handler().postDelayed(this, 100);
            }
        });

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                if(mediaPlayer!=null && b){
                    mediaPlayer.seekTo(i);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
    }

    private void setResourcesWithMusic() {
        currentSong = songsList.get(MiMediaPlayer.currentIndex);
        tituloTV.setText(currentSong.getTitle());
        tiempoTotal.setText(convertToMMSS(currentSong.getDuration()));
        pauseBoton.setOnClickListener(view -> pausePlay());
        nextBoton.setOnClickListener(view -> playNextSong());
        previousBoton.setOnClickListener(view -> playPreviousSong());

        playMusic();
    }

    private void playMusic(){
        mediaPlayer.reset();
        try {
            mediaPlayer.setDataSource(currentSong.getPath());
            mediaPlayer.prepare();
            mediaPlayer.start();
            seekBar.setProgress(0);
            seekBar.setMax(mediaPlayer.getDuration());
        } catch(IOException e){
            e.printStackTrace();
        }
    }

    private void playNextSong(){
        if(MiMediaPlayer.currentIndex== songsList.size()-1){
            return;
        }

        MiMediaPlayer.currentIndex +=1;
        mediaPlayer.reset();
        setResourcesWithMusic();
    }

    private void playPreviousSong(){
        if(MiMediaPlayer.currentIndex== 0){
            return;
        }

        MiMediaPlayer.currentIndex -=1;
        mediaPlayer.reset();
        setResourcesWithMusic();
    }

    private void pausePlay(){
        if(mediaPlayer.isPlaying()){
            mediaPlayer.pause();
        }else{
            mediaPlayer.start();
        }
    }

    public static String convertToMMSS(String duracion){
        long millis = Long.parseLong(duracion);
        return String.format("%02d:%02d",
                TimeUnit.MILLISECONDS.toMinutes(millis) % TimeUnit.HOURS.toMinutes(1),
                TimeUnit.MILLISECONDS.toMinutes(millis) % TimeUnit.MINUTES.toSeconds(1));
    }
}