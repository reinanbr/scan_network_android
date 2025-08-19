package com.example.wifibluetoothscanner;

import android.net.wifi.ScanResult;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class WifiAdapter extends RecyclerView.Adapter<WifiAdapter.WifiViewHolder> {

    private List<ScanResult> wifiScanResults;

    public WifiAdapter(List<ScanResult> wifiScanResults) {
        this.wifiScanResults = wifiScanResults;
    }

    @NonNull
    @Override
    public WifiViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_wifi, parent, false);
        return new WifiViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull WifiViewHolder holder, int position) {
        ScanResult scanResult = wifiScanResults.get(position);
        
        String ssid = scanResult.SSID;
        if (ssid == null || ssid.isEmpty()) {
            ssid = "Rede Oculta";
        }
        
        holder.ssidTextView.setText(ssid);
        holder.bssidTextView.setText("BSSID: " + scanResult.BSSID);
        holder.signalTextView.setText("Sinal: " + scanResult.level + " dBm");
        holder.frequencyTextView.setText("Frequência: " + scanResult.frequency + " MHz");
        
        String capabilities = scanResult.capabilities;
        if (capabilities.contains("WPA") || capabilities.contains("WEP")) {
            holder.securityTextView.setText("Segurança: " + getSecurityType(capabilities));
        } else {
            holder.securityTextView.setText("Segurança: Aberta");
        }
    }

    @Override
    public int getItemCount() {
        return wifiScanResults.size();
    }

    private String getSecurityType(String capabilities) {
        if (capabilities.contains("WPA3")) {
            return "WPA3";
        } else if (capabilities.contains("WPA2")) {
            return "WPA2";
        } else if (capabilities.contains("WPA")) {
            return "WPA";
        } else if (capabilities.contains("WEP")) {
            return "WEP";
        } else {
            return "Aberta";
        }
    }

    static class WifiViewHolder extends RecyclerView.ViewHolder {
        TextView ssidTextView;
        TextView bssidTextView;
        TextView signalTextView;
        TextView frequencyTextView;
        TextView securityTextView;

        public WifiViewHolder(@NonNull View itemView) {
            super(itemView);
            ssidTextView = itemView.findViewById(R.id.ssidTextView);
            bssidTextView = itemView.findViewById(R.id.bssidTextView);
            signalTextView = itemView.findViewById(R.id.signalTextView);
            frequencyTextView = itemView.findViewById(R.id.frequencyTextView);
            securityTextView = itemView.findViewById(R.id.securityTextView);
        }
    }
}
