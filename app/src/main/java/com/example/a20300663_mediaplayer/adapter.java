package com.example.a20300663_mediaplayer;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class adapter extends RecyclerView.Adapter<adapter.ViewHolder>{

    ArrayList<AudioModel> songsList;
    Context context;

    public adapter(ArrayList<AudioModel> songsList, Context context) {
        this.songsList = songsList;
        this.context = context;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recycler_item,parent,false);
        return new adapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        AudioModel songData = songsList.get(position);
        holder.tituloTextView.setText(songData.getTitle());
        int pos = position;

        if(MiMediaPlayer.currentIndex==position){
            holder.tituloTextView.setTextColor(Color.parseColor("#FF0000"));
        }else{
            holder.tituloTextView.setTextColor(Color.parseColor("#000000"));
        }

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                MiMediaPlayer.getInstance().reset();
                MiMediaPlayer.currentIndex = pos;
                Intent intent = new Intent(context,MusicPlayerActivity.class);
                intent.putExtra("LIST",songsList);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return songsList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder{

        TextView tituloTextView;
        ImageView iconImageView;
        public ViewHolder(View itemView){
            super(itemView);
            tituloTextView = itemView.findViewById(R.id.musica_titulo);
            iconImageView = itemView.findViewById(R.id.icon_view);
        }
    }
}
