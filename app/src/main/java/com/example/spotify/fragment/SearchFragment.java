package com.example.spotify.fragment;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import com.example.spotify.R;
import com.example.spotify.adapter.CategoryAdapter;
import com.example.spotify.model.Category;
import java.util.ArrayList;
import java.util.List;

public class SearchFragment extends Fragment {

    private GridView categoriesGrid;
    private CategoryAdapter categoryAdapter;

    public SearchFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_search, container, false);

        initViews(view);
        setupCategories();

        return view;
    }

    private void initViews(View view) {
        categoriesGrid = view.findViewById(R.id.categories_grid);
    }

    private void setupCategories() {
        List<Category> categories = new ArrayList<>();
        categories.add(new Category("Podcasts", R.drawable.category_podcasts));
        categories.add(new Category("Live Events", R.drawable.category_live));
        categories.add(new Category("Made For You", R.drawable.category_made_for_you));
        categories.add(new Category("New Releases", R.drawable.category_new_releases));
        categories.add(new Category("Pop", R.drawable.category_pop));
        categories.add(new Category("Hip-Hop", R.drawable.category_hiphop));
        categories.add(new Category("Rock", R.drawable.category_rock));
        categories.add(new Category("Summer", R.drawable.category_summer));
        categories.add(new Category("Chill", R.drawable.category_chill));
        categories.add(new Category("Workout", R.drawable.category_workout));

        categoryAdapter = new CategoryAdapter(getContext(), categories);
        categoriesGrid.setAdapter(categoryAdapter);

        // Добавляем обработчик клика
        categoriesGrid.setOnItemClickListener((parent, view, position, id) -> {
            Category selectedCategory = categories.get(position);
            // Обработка выбора категории
            // Можно добавить переход к списку контента по категории
        });
    }
}