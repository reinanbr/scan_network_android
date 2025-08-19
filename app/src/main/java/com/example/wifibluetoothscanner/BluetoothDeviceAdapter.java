package com.example.wifibluetoothscanner;

import android.Manifest;
import android.bluetooth.BluetoothDevice;
import android.content.pm.PackageManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class BluetoothDeviceAdapter extends RecyclerView.Adapter<BluetoothDeviceAdapter.BluetoothViewHolder> {

    private List<BluetoothDevice> bluetoothDevices;

    public BluetoothDeviceAdapter(List<BluetoothDevice> bluetoothDevices) {
        this.bluetoothDevices = bluetoothDevices;
    }

    @NonNull
    @Override
    public BluetoothViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_bluetooth, parent, false);
        return new BluetoothViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BluetoothViewHolder holder, int position) {
        BluetoothDevice device = bluetoothDevices.get(position);
        
        String deviceName = "Dispositivo Desconhecido";
        if (ActivityCompat.checkSelfPermission(holder.itemView.getContext(), 
                Manifest.permission.BLUETOOTH_CONNECT) == PackageManager.PERMISSION_GRANTED) {
            if (device.getName() != null && !device.getName().isEmpty()) {
                deviceName = device.getName();
            }
        }
        
        holder.nameTextView.setText(deviceName);
        holder.addressTextView.setText("Endereço: " + device.getAddress());
        
        int deviceType = device.getType();
        String typeString;
        switch (deviceType) {
            case BluetoothDevice.DEVICE_TYPE_CLASSIC:
                typeString = "Clássico";
                break;
            case BluetoothDevice.DEVICE_TYPE_LE:
                typeString = "Low Energy";
                break;
            case BluetoothDevice.DEVICE_TYPE_DUAL:
                typeString = "Dual Mode";
                break;
            default:
                typeString = "Desconhecido";
                break;
        }
        holder.typeTextView.setText("Tipo: " + typeString);
        
        int bondState = device.getBondState();
        String bondString;
        switch (bondState) {
            case BluetoothDevice.BOND_BONDED:
                bondString = "Pareado";
                break;
            case BluetoothDevice.BOND_BONDING:
                bondString = "Pareando...";
                break;
            case BluetoothDevice.BOND_NONE:
            default:
                bondString = "Não Pareado";
                break;
        }
        holder.bondStateTextView.setText("Estado: " + bondString);
    }

    @Override
    public int getItemCount() {
        return bluetoothDevices.size();
    }

    static class BluetoothViewHolder extends RecyclerView.ViewHolder {
        TextView nameTextView;
        TextView addressTextView;
        TextView typeTextView;
        TextView bondStateTextView;

        public BluetoothViewHolder(@NonNull View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(R.id.nameTextView);
            addressTextView = itemView.findViewById(R.id.addressTextView);
            typeTextView = itemView.findViewById(R.id.typeTextView);
            bondStateTextView = itemView.findViewById(R.id.bondStateTextView);
        }
    }
}
