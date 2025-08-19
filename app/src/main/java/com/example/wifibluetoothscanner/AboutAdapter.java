package com.example.wifibluetoothscanner;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AboutAdapter extends RecyclerView.Adapter<AboutAdapter.AboutViewHolder> {

    public static class AboutItem {
        public String title;
        public String content;
        public int icon;
        public Runnable onClickAction;

        public AboutItem(String title, String content, int icon, Runnable onClickAction) {
            this.title = title;
            this.content = content;
            this.icon = icon;
            this.onClickAction = onClickAction;
        }
    }

    private List<AboutItem> aboutItems;

    public AboutAdapter(List<AboutItem> aboutItems) {
        this.aboutItems = aboutItems;
    }

    @NonNull
    @Override
    public AboutViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_about, parent, false);
        return new AboutViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AboutViewHolder holder, int position) {
        AboutItem item = aboutItems.get(position);
        
        holder.titleTextView.setText(item.title);
        holder.contentTextView.setText(item.content);
        holder.iconImageView.setImageResource(item.icon);
        
        if (item.onClickAction != null) {
            holder.itemView.setOnClickListener(v -> item.onClickAction.run());
        }
    }

    @Override
    public int getItemCount() {
        return aboutItems.size();
    }

    static class AboutViewHolder extends RecyclerView.ViewHolder {
        ImageView iconImageView;
        TextView titleTextView;
        TextView contentTextView;

        public AboutViewHolder(@NonNull View itemView) {
            super(itemView);
            iconImageView = itemView.findViewById(R.id.aboutIcon);
            titleTextView = itemView.findViewById(R.id.aboutTitle);
            contentTextView = itemView.findViewById(R.id.aboutContent);
        }
    }
}
