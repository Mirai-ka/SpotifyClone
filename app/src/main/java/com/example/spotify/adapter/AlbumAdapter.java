package com.example.spotify.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.spotify.R;
import com.example.spotify.model.Album;
import java.util.List;

public class AlbumAdapter extends RecyclerView.Adapter<AlbumAdapter.AlbumViewHolder> {

    private List<Album> albums;

    public AlbumAdapter(List<Album> albums) { this.albums = albums; }

    @NonNull
    @Override
    public AlbumViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_album, parent, false);
        return new AlbumViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AlbumViewHolder holder, int position) {
        Album album = albums.get(position);
        holder.name.setText(album.getName());
        holder.cover.setImageResource(album.getCoverResId());
    }

    @Override
    public int getItemCount() { return albums.size(); }

    public static class AlbumViewHolder extends RecyclerView.ViewHolder {
        TextView name;
        ImageView cover;

        public AlbumViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.album_name);
            cover = itemView.findViewById(R.id.album_cover);
        }
    }
}
