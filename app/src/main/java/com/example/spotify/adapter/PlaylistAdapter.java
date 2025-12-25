package com.example.spotify.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.spotify.R;
import com.example.spotify.model.Playlist;
import java.util.List;

public class PlaylistAdapter extends RecyclerView.Adapter<PlaylistAdapter.PlaylistViewHolder> {

    public interface OnPlaylistClickListener {
        void onPlaylistClick(Playlist playlist);
    }

    private List<Playlist> playlists;
    private OnPlaylistClickListener listener;

    public PlaylistAdapter(List<Playlist> playlists, OnPlaylistClickListener listener) {
        this.playlists = playlists;
        this.listener = listener;
    }

    // Старый конструктор для обратной совместимости
    public PlaylistAdapter(List<Playlist> playlists) {
        this.playlists = playlists;
        this.listener = null;
    }

    @NonNull
    @Override
    public PlaylistViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_playlist, parent, false);
        return new PlaylistViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlaylistViewHolder holder, int position) {
        Playlist playlist = playlists.get(position);
        holder.name.setText(playlist.getName());

        // Устанавливаем изображение, если есть ресурс
        if (playlist.getCoverResId() != 0) {
            holder.cover.setImageResource(playlist.getCoverResId());
        }

        // Обработчик клика
        if (listener != null) {
            holder.itemView.setOnClickListener(v -> listener.onPlaylistClick(playlist));
        }
    }

    @Override
    public int getItemCount() {
        return playlists != null ? playlists.size() : 0;
    }

    public static class PlaylistViewHolder extends RecyclerView.ViewHolder {
        TextView name;
        ImageView cover;

        public PlaylistViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.playlist_name);
            cover = itemView.findViewById(R.id.playlist_cover);
        }
    }
}