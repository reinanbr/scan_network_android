package com.example.wifibluetoothscanner;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import java.util.ArrayList;
import java.util.List;

public class CellTowerAdapter extends RecyclerView.Adapter<CellTowerAdapter.CellTowerViewHolder> {
    private List<CellTower> cellTowers;
    private Context context;

    public CellTowerAdapter(Context context) {
        this.context = context;
        this.cellTowers = new ArrayList<>();
    }

    @NonNull
    @Override
    public CellTowerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_cell_tower, parent, false);
        return new CellTowerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CellTowerViewHolder holder, int position) {
        CellTower cellTower = cellTowers.get(position);
        
        holder.operatorName.setText(cellTower.getOperatorName());
        holder.networkType.setText(cellTower.getNetworkType() + " (" + cellTower.getCellType() + ")");
        
        // Formatação do código da operadora
        String operatorCode = cellTower.getOperatorCode();
        if (operatorCode != null && !operatorCode.equals("000-00")) {
            holder.operatorCode.setText("Código: " + operatorCode);
            holder.operatorCode.setVisibility(View.VISIBLE);
        } else {
            holder.operatorCode.setVisibility(View.GONE);
        }
        
        // Cell ID e LAC
        if (cellTower.getCellId() > 0) {
            holder.cellId.setText("Cell ID: " + cellTower.getCellId());
            holder.cellId.setVisibility(View.VISIBLE);
        } else {
            holder.cellId.setVisibility(View.GONE);
        }
        
        if (cellTower.getLocationAreaCode() > 0) {
            holder.locationAreaCode.setText("LAC: " + cellTower.getLocationAreaCode());
            holder.locationAreaCode.setVisibility(View.VISIBLE);
        } else {
            holder.locationAreaCode.setVisibility(View.GONE);
        }
        
        // Força do sinal
        if (cellTower.getSignalStrength() > -150) {
            holder.signalStrength.setText("Sinal: " + cellTower.getSignalStrength() + " dBm (" + cellTower.getSignalQuality() + ")");
            holder.signalStrength.setVisibility(View.VISIBLE);
            
            // Cor baseada na qualidade do sinal
            int color;
            if (cellTower.getSignalStrength() >= -70) {
                color = context.getResources().getColor(android.R.color.holo_green_dark);
            } else if (cellTower.getSignalStrength() >= -85) {
                color = context.getResources().getColor(android.R.color.holo_green_light);
            } else if (cellTower.getSignalStrength() >= -100) {
                color = context.getResources().getColor(android.R.color.holo_orange_light);
            } else {
                color = context.getResources().getColor(android.R.color.holo_red_light);
            }
            holder.signalStrength.setTextColor(color);
        } else {
            holder.signalStrength.setVisibility(View.GONE);
        }
        
        // Frequência
        if (cellTower.getFrequency() > 0) {
            holder.frequency.setText("Frequência: " + cellTower.getFrequencyBand());
            holder.frequency.setVisibility(View.VISIBLE);
        } else {
            holder.frequency.setVisibility(View.GONE);
        }
        
        // Status de registro
        if (cellTower.isRegistered()) {
            holder.status.setText("Conectado");
            holder.status.setTextColor(context.getResources().getColor(android.R.color.holo_green_dark));
            holder.cardView.setStrokeColor(context.getResources().getColor(android.R.color.holo_green_light));
            holder.cardView.setStrokeWidth(2);
        } else {
            holder.status.setText("Torre Vizinha");
            holder.status.setTextColor(context.getResources().getColor(android.R.color.darker_gray));
            holder.cardView.setStrokeWidth(0);
        }
    }

    @Override
    public int getItemCount() {
        return cellTowers.size();
    }

    public void updateCellTowers(List<CellTower> newCellTowers) {
        this.cellTowers.clear();
        if (newCellTowers != null) {
            this.cellTowers.addAll(newCellTowers);
        }
        notifyDataSetChanged();
    }

    public void clearCellTowers() {
        this.cellTowers.clear();
        notifyDataSetChanged();
    }

    static class CellTowerViewHolder extends RecyclerView.ViewHolder {
        MaterialCardView cardView;
        TextView operatorName;
        TextView networkType;
        TextView operatorCode;
        TextView cellId;
        TextView locationAreaCode;
        TextView signalStrength;
        TextView frequency;
        TextView status;

        public CellTowerViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.cellTowerCard);
            operatorName = itemView.findViewById(R.id.operatorName);
            networkType = itemView.findViewById(R.id.networkType);
            operatorCode = itemView.findViewById(R.id.operatorCode);
            cellId = itemView.findViewById(R.id.cellId);
            locationAreaCode = itemView.findViewById(R.id.locationAreaCode);
            signalStrength = itemView.findViewById(R.id.signalStrength);
            frequency = itemView.findViewById(R.id.frequency);
            status = itemView.findViewById(R.id.status);
        }
    }
}
