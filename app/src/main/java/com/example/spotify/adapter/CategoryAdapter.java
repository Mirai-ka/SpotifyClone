package com.example.spotify.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.example.spotify.R;
import com.example.spotify.model.Category;
import java.util.List;

public class CategoryAdapter extends ArrayAdapter<Category> {

    public CategoryAdapter(@NonNull Context context, @NonNull List<Category> categories) {
        super(context, 0, categories);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(
                    R.layout.item_category, parent, false);
        }

        Category category = getItem(position);

        ImageView categoryImage = convertView.findViewById(R.id.category_image);
        TextView categoryName = convertView.findViewById(R.id.category_name);

        if (category != null) {
            categoryImage.setImageResource(category.getImageResId());
            categoryName.setText(category.getName());
        }

        return convertView;
    }
}