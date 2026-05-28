package com.example.sportsnews;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class FeaturedAdapter extends RecyclerView.Adapter<FeaturedAdapter.VH> {

    List<NewsItem> list;
    OnItemClick listener;

    public interface OnItemClick { void onClick(NewsItem item); }

    public FeaturedAdapter(List<NewsItem> list, OnItemClick listener) {
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_featured, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        NewsItem item = list.get(position);
        holder.viewColor.setBackgroundColor(item.color);
        holder.tvTitle.setText(item.title);
        holder.itemView.setOnClickListener(v -> listener.onClick(item));
    }

    @Override public int getItemCount() { return list.size(); }

    static class VH extends RecyclerView.ViewHolder {
        View viewColor;
        TextView tvTitle;
        VH(View v) {
            super(v);
            viewColor = v.findViewById(R.id.viewColor);
            tvTitle   = v.findViewById(R.id.tvTitle);
        }
    }
}