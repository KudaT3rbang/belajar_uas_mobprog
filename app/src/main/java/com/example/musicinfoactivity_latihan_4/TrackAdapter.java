package com.example.musicinfoactivity_latihan_4;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TrackAdapter extends RecyclerView.Adapter<TrackAdapter.CardViewHolder> {

    private List<Track> trackList;

    private Context context;

    public TrackAdapter(List<Track> trackList, Context context) {
        this.trackList = trackList;
        this.context = context;
    }

    @NonNull
    @Override
    public TrackAdapter.CardViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.track_item, parent, false);
        return new CardViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TrackAdapter.CardViewHolder holder, int position) {
        Track track = trackList.get(position);
        holder.title.setText(track.getTitle());
        holder.artist.setText(track.getArtist().getName());

        holder.playBtn.setOnClickListener(v -> {
            Intent intent = new Intent(context, MusicService.class);
            intent.putExtra("preview", track.getPreview());
            context.startService(intent);
        });

        holder.stopBtn.setOnClickListener(v -> {
            context.stopService(new Intent(context, MusicService.class));
        });
    }

    @Override
    public int getItemCount() {
        return trackList.size();
    }

    public class CardViewHolder extends RecyclerView.ViewHolder {
        TextView title, artist;

        Button playBtn, stopBtn;
        public CardViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.tv_title);
            artist = itemView.findViewById(R.id.tv_artist);
            playBtn = itemView.findViewById(R.id.btn_play);
            stopBtn = itemView.findViewById(R.id.btn_stop);
        }
    }
}
