package com.example.wifibluetoothscanner;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SettingsAdapter extends RecyclerView.Adapter<SettingsAdapter.SettingViewHolder> {

    public static class SettingItem {
        public String title;
        public String description;
        public int icon;
        public boolean hasSwitch;
        public boolean switchValue;
        public Runnable onClickAction;

        public SettingItem(String title, String description, int icon, boolean hasSwitch, boolean switchValue, Runnable onClickAction) {
            this.title = title;
            this.description = description;
            this.icon = icon;
            this.hasSwitch = hasSwitch;
            this.switchValue = switchValue;
            this.onClickAction = onClickAction;
        }
    }

    private List<SettingItem> settingItems;

    public SettingsAdapter(List<SettingItem> settingItems) {
        this.settingItems = settingItems;
    }

    @NonNull
    @Override
    public SettingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_setting, parent, false);
        return new SettingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SettingViewHolder holder, int position) {
        SettingItem item = settingItems.get(position);
        
        holder.titleTextView.setText(item.title);
        holder.descriptionTextView.setText(item.description);
        holder.iconImageView.setImageResource(item.icon);
        
        if (item.onClickAction != null) {
            holder.itemView.setOnClickListener(v -> item.onClickAction.run());
        }
    }

    @Override
    public int getItemCount() {
        return settingItems.size();
    }

    static class SettingViewHolder extends RecyclerView.ViewHolder {
        ImageView iconImageView;
        TextView titleTextView;
        TextView descriptionTextView;

        public SettingViewHolder(@NonNull View itemView) {
            super(itemView);
            iconImageView = itemView.findViewById(R.id.settingIcon);
            titleTextView = itemView.findViewById(R.id.settingName);
                        descriptionTextView = itemView.findViewById(R.id.settingDescription);
        }
    }
}
