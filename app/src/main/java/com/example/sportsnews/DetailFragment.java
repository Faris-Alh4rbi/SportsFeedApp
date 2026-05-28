package com.example.sportsnews;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class DetailFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_detail, container, false);

        int itemId = getArguments() != null ? getArguments().getInt("item_id") : -1;

        // Find the news item
        NewsItem item = null;
        for (NewsItem n : DataSource.getAllNews()) {
            if (n.id == itemId) { item = n; break; }
        }
        if (item == null) return view;

        NewsItem finalItem = item;

        // Set views
        view.findViewById(R.id.viewImage).setBackgroundColor(item.color);
        ((TextView) view.findViewById(R.id.tvCategory)).setText(item.category);
        ((TextView) view.findViewById(R.id.tvTitle)).setText(item.title);
        ((TextView) view.findViewById(R.id.tvDescription)).setText(item.description);

        // Bookmark button
        Button btnBookmark = view.findViewById(R.id.btnBookmark);
        updateBookmarkButton(btnBookmark, itemId);
        btnBookmark.setOnClickListener(v -> {
            if (BookmarkManager.isBookmarked(requireContext(), finalItem.id)) {
                BookmarkManager.removeBookmark(requireContext(), finalItem.id);
            } else {
                BookmarkManager.addBookmark(requireContext(), finalItem.id);
            }
            updateBookmarkButton(btnBookmark, finalItem.id);
        });

        // Related stories — same category, different item
        List<NewsItem> related = new ArrayList<>();
        for (NewsItem n : DataSource.getAllNews()) {
            if (n.category.equals(item.category) && n.id != item.id) {
                related.add(n);
            }
        }
        RecyclerView rvRelated = view.findViewById(R.id.rvRelated);
        rvRelated.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvRelated.setAdapter(new RelatedAdapter(related, relatedItem -> {
            DetailFragment next = new DetailFragment();
            Bundle args = new Bundle();
            args.putInt("item_id", relatedItem.id);
            next.setArguments(args);
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragmentContainer, next)
                    .addToBackStack(null)
                    .commit();
        }));

        return view;
    }

    void updateBookmarkButton(Button btn, int id) {
        if (BookmarkManager.isBookmarked(requireContext(), id)) {
            btn.setText("Bookmarked ✓");
        } else {
            btn.setText("Bookmark");
        }
    }
}