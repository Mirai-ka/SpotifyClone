package com.example.spotify.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.spotify.R;
import com.example.spotify.model.Artist;
import java.util.List;

public class ArtistAdapter extends RecyclerView.Adapter<ArtistAdapter.ArtistViewHolder> {

    private List<Artist> artists;

    public ArtistAdapter(List<Artist> artists) { this.artists = artists; }

    @NonNull
    @Override
    public ArtistViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_artist, parent, false);
        return new ArtistViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ArtistViewHolder holder, int position) {
        Artist artist = artists.get(position);
        holder.name.setText(artist.getName());
        holder.photo.setImageResource(artist.getPhotoResId());
    }

    @Override
    public int getItemCount() { return artists.size(); }

    public static class ArtistViewHolder extends RecyclerView.ViewHolder {
        TextView name;
        ImageView photo;

        public ArtistViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.artist_name);
            photo = itemView.findViewById(R.id.artist_photo);
        }
    }
}
