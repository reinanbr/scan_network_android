package com.example.wifibluetoothscanner;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class NetworkDeviceAdapter extends RecyclerView.Adapter<NetworkDeviceAdapter.NetworkViewHolder> {

    private List<NetworkDevice> networkDevices;

    public NetworkDeviceAdapter(List<NetworkDevice> networkDevices) {
        this.networkDevices = networkDevices;
    }

    @NonNull
    @Override
    public NetworkViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_network_device, parent, false);
        return new NetworkViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NetworkViewHolder holder, int position) {
        NetworkDevice device = networkDevices.get(position);
        
        holder.ipAddressTextView.setText("IP: " + device.getIpAddress());
        holder.hostnameTextView.setText("Hostname: " + device.getHostname());
        holder.macAddressTextView.setText("MAC: " + device.getMacAddress());
        holder.vendorTextView.setText("Fabricante: " + device.getVendor());
        
        // Status de conectividade
        if (device.isReachable()) {
            holder.statusTextView.setText("Status: Online");
            holder.statusTextView.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), android.R.color.holo_green_dark));
            
            if (device.getResponseTime() > 0) {
                holder.responseTimeTextView.setText("Resposta: " + device.getResponseTime() + "ms");
                holder.responseTimeTextView.setVisibility(View.VISIBLE);
            } else {
                holder.responseTimeTextView.setVisibility(View.GONE);
            }
        } else {
            holder.statusTextView.setText("Status: Offline");
            holder.statusTextView.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), android.R.color.holo_red_dark));
            holder.responseTimeTextView.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return networkDevices.size();
    }

    static class NetworkViewHolder extends RecyclerView.ViewHolder {
        TextView ipAddressTextView;
        TextView hostnameTextView;
        TextView macAddressTextView;
        TextView vendorTextView;
        TextView statusTextView;
        TextView responseTimeTextView;

        public NetworkViewHolder(@NonNull View itemView) {
            super(itemView);
            ipAddressTextView = itemView.findViewById(R.id.ipAddressTextView);
            hostnameTextView = itemView.findViewById(R.id.hostnameTextView);
            macAddressTextView = itemView.findViewById(R.id.macAddressTextView);
            vendorTextView = itemView.findViewById(R.id.vendorTextView);
            statusTextView = itemView.findViewById(R.id.statusTextView);
            responseTimeTextView = itemView.findViewById(R.id.responseTimeTextView);
        }
    }
}
