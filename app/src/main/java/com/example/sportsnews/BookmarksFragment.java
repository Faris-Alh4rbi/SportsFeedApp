package com.example.sportsnews;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class BookmarksFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_bookmarks, container, false);

        Set<String> bookmarkedIds = BookmarkManager.getAll(requireContext());
        List<NewsItem> bookmarked = new ArrayList<>();
        for (NewsItem item : DataSource.getAllNews()) {
            if (bookmarkedIds.contains(String.valueOf(item.id))) {
                bookmarked.add(item);
            }
        }

        RecyclerView rv = view.findViewById(R.id.rvBookmarks);
        rv.setLayoutManager(new LinearLayoutManager(requireContext()));
        rv.setAdapter(new NewsAdapter(bookmarked, item -> {
            DetailFragment detail = new DetailFragment();
            Bundle args = new Bundle();
            args.putInt("item_id", item.id);
            detail.setArguments(args);
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragmentContainer, detail)
                    .addToBackStack(null)
                    .commit();
        }));

        return view;
    }
}