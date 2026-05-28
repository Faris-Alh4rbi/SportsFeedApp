package com.example.sportsnews;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class NewsAdapter extends RecyclerView.Adapter<NewsAdapter.VH> {

    List<NewsItem> list;
    FeaturedAdapter.OnItemClick listener;

    public NewsAdapter(List<NewsItem> list, FeaturedAdapter.OnItemClick listener) {
        this.list = list;
        this.listener = listener;
    }

    public void updateList(List<NewsItem> newList) {
        list = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_news, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        NewsItem item = list.get(position);
        holder.viewColor.setBackgroundColor(item.color);
        holder.tvCategory.setText(item.category);
        holder.tvTitle.setText(item.title);
        holder.tvDesc.setText(item.description);
        holder.itemView.setOnClickListener(v -> listener.onClick(item));
    }

    @Override public int getItemCount() { return list.size(); }

    static class VH extends RecyclerView.ViewHolder {
        View viewColor;
        TextView tvCategory, tvTitle, tvDesc;
        VH(View v) {
            super(v);
            viewColor  = v.findViewById(R.id.viewColor);
            tvCategory = v.findViewById(R.id.tvCategory);
            tvTitle    = v.findViewById(R.id.tvTitle);
            tvDesc     = v.findViewById(R.id.tvDesc);
        }
    }
}