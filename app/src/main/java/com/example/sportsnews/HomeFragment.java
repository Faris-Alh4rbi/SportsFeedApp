package com.example.sportsnews;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    List<NewsItem> allNews;
    List<NewsItem> filteredNews;
    NewsAdapter newsAdapter;
    FeaturedAdapter featuredAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        allNews      = DataSource.getAllNews();
        filteredNews = new ArrayList<>(allNews);

        // Spinner setup
        Spinner spinner = view.findViewById(R.id.spinnerCategory);
        String[] categories = {"All", "Football", "Basketball", "Cricket"};
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_dropdown_item, categories);
        spinner.setAdapter(spinnerAdapter);
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View v, int pos, long id) {
                filterByCategory(categories[pos]);
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Featured RecyclerView (horizontal)
        RecyclerView rvFeatured = view.findViewById(R.id.rvFeatured);
        rvFeatured.setLayoutManager(new LinearLayoutManager(
                requireContext(), LinearLayoutManager.HORIZONTAL, false));
        featuredAdapter = new FeaturedAdapter(allNews, this::openDetail);
        rvFeatured.setAdapter(featuredAdapter);

        // News RecyclerView (vertical)
        RecyclerView rvNews = view.findViewById(R.id.rvNews);
        rvNews.setLayoutManager(new LinearLayoutManager(requireContext()));
        newsAdapter = new NewsAdapter(filteredNews, this::openDetail);
        rvNews.setAdapter(newsAdapter);

        return view;
    }

    void filterByCategory(String category) {
        filteredNews = new ArrayList<>();
        for (NewsItem item : allNews) {
            if (category.equals("All") || item.category.equals(category)) {
                filteredNews.add(item);
            }
        }
        newsAdapter.updateList(filteredNews);
    }

    void openDetail(NewsItem item) {
        DetailFragment detail = new DetailFragment();
        Bundle args = new Bundle();
        args.putInt("item_id", item.id);
        detail.setArguments(args);
        requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, detail)
                .addToBackStack(null)
                .commit();
    }
}