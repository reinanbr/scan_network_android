package com.example.wifibluetoothscanner;

import android.Manifest;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final int PERMISSION_REQUEST_CODE = 1;
    
    private WifiManager wifiManager;
    private BluetoothAdapter bluetoothAdapter;
    
    private RecyclerView recyclerView;
    private SwipeRefreshLayout swipeRefreshLayout;
    private TabLayout tabLayout;
    
    private WifiAdapter wifiAdapter;
    private BluetoothDeviceAdapter bluetoothDeviceAdapter;
    private NetworkDeviceAdapter networkDeviceAdapter;
    private CellTowerAdapter cellTowerAdapter;
    private SettingsAdapter settingsAdapter;
    private AboutAdapter aboutAdapter;
    
    private List<ScanResult> wifiScanResults = new ArrayList<>();
    private List<BluetoothDevice> bluetoothDevices = new ArrayList<>();
    private List<NetworkDevice> networkDevices = new ArrayList<>();
    private List<CellTower> cellTowers = new ArrayList<>();
    private List<SettingsAdapter.SettingItem> settingItems = new ArrayList<>();
    private List<AboutAdapter.AboutItem> aboutItems = new ArrayList<>();
    
    private int currentTabPosition = 0;
    private NetworkScanner networkScanner;
    private CellularScanner cellularScanner;

    // BroadcastReceiver para resultados do WiFi
    private BroadcastReceiver wifiScanReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            boolean success = intent.getBooleanExtra(WifiManager.EXTRA_RESULTS_UPDATED, false);
            if (success) {
                scanSuccess();
            } else {
                scanFailure();
            }
        }
    };

    // BroadcastReceiver para descoberta de dispositivos Bluetooth
    private BroadcastReceiver bluetoothReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (BluetoothDevice.ACTION_FOUND.equals(action)) {
                BluetoothDevice device = intent.getParcelableExtra(BluetoothDevice.EXTRA_DEVICE);
                if (device != null && !bluetoothDevices.contains(device)) {
                    bluetoothDevices.add(device);
                    if (currentTabPosition == 1) {
                        bluetoothDeviceAdapter.notifyDataSetChanged();
                    }
                }
            } else if (BluetoothAdapter.ACTION_DISCOVERY_FINISHED.equals(action)) {
                swipeRefreshLayout.setRefreshing(false);
                Toast.makeText(MainActivity.this, "Escaneamento Bluetooth concluído", Toast.LENGTH_SHORT).show();
            }
        }
    };

    private ActivityResultLauncher<Intent> bluetoothEnableLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK) {
                    Toast.makeText(this, "Bluetooth habilitado", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Bluetooth precisa ser habilitado para funcionar", Toast.LENGTH_SHORT).show();
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupAdapters();
        setupTabLayout();
        initializeManagers();
        checkPermissions();
    }

    private void initViews() {
        recyclerView = findViewById(R.id.recyclerView);
        swipeRefreshLayout = findViewById(R.id.swipeRefreshLayout);
        tabLayout = findViewById(R.id.tabLayout);
        
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        swipeRefreshLayout.setOnRefreshListener(() -> {
            switch (currentTabPosition) {
                case 0: // WiFi
                    startWifiScan();
                    break;
                case 1: // Bluetooth
                    startBluetoothScan();
                    break;
                case 2: // Rede
                    startNetworkScan();
                    break;
                case 3: // Celular
                    startCellularScan();
                    break;
                case 4: // Configurações - não precisa refresh
                case 5: // Sobre - não precisa refresh
                    swipeRefreshLayout.setRefreshing(false);
                    break;
            }
        });
    }

    private void setupAdapters() {
        wifiAdapter = new WifiAdapter(wifiScanResults);
        bluetoothDeviceAdapter = new BluetoothDeviceAdapter(bluetoothDevices);
        networkDeviceAdapter = new NetworkDeviceAdapter(networkDevices);
        cellTowerAdapter = new CellTowerAdapter(this);
        
        // Setup Settings
        setupSettingsItems();
        settingsAdapter = new SettingsAdapter(settingItems);
        
        // Setup About
        setupAboutItems();
        aboutAdapter = new AboutAdapter(aboutItems);
        
        // Inicializar NetworkScanner
        networkScanner = new NetworkScanner(this, new NetworkScanner.NetworkScanCallback() {
            @Override
            public void onDeviceFound(NetworkDevice device) {
                runOnUiThread(() -> {
                    if (currentTabPosition == 2) {
                        networkDeviceAdapter.notifyDataSetChanged();
                    }
                });
            }

            @Override
            public void onScanCompleted(List<NetworkDevice> devices) {
                runOnUiThread(() -> {
                    swipeRefreshLayout.setRefreshing(false);
                    Toast.makeText(MainActivity.this, "Escaneamento de rede concluído. " + devices.size() + " dispositivos encontrados", Toast.LENGTH_SHORT).show();
                });
            }

            @Override
            public void onScanStarted() {
                runOnUiThread(() -> {
                    Toast.makeText(MainActivity.this, "Iniciando escaneamento de rede...", Toast.LENGTH_SHORT).show();
                });
            }
        });
        
        // Inicializar CellularScanner
        cellularScanner = new CellularScanner(this);
        cellularScanner.setOnCellTowersFoundListener(new CellularScanner.OnCellTowersFoundListener() {
            @Override
            public void onCellTowersFound(List<CellTower> towers) {
                runOnUiThread(() -> {
                    cellTowers.clear();
                    cellTowers.addAll(towers);
                    cellTowerAdapter.updateCellTowers(cellTowers);
                    swipeRefreshLayout.setRefreshing(false);
                    Toast.makeText(MainActivity.this, "Encontradas " + towers.size() + " torres de celular", Toast.LENGTH_SHORT).show();
                });
            }

            @Override
            public void onScanError(String error) {
                runOnUiThread(() -> {
                    swipeRefreshLayout.setRefreshing(false);
                    Toast.makeText(MainActivity.this, "Erro no scan celular: " + error, Toast.LENGTH_SHORT).show();
                });
            }
        });
    }

    private void setupSettingsItems() {
        settingItems.clear();
        
        settingItems.add(new SettingsAdapter.SettingItem(
            "Intervalo de Scan",
            "Configurar frequência de atualização automática",
            android.R.drawable.ic_menu_recent_history,
            false,
            false,
            () -> Toast.makeText(this, "Configuração de intervalo", Toast.LENGTH_SHORT).show()
        ));
        
        settingItems.add(new SettingsAdapter.SettingItem(
            "Notificações",
            "Alertas para novos dispositivos encontrados",
            android.R.drawable.ic_popup_reminder,
            false,
            false,
            () -> Toast.makeText(this, "Configuração de notificações", Toast.LENGTH_SHORT).show()
        ));
        
        settingItems.add(new SettingsAdapter.SettingItem(
            "Tema",
            "Claro, escuro ou automático",
            android.R.drawable.ic_menu_day,
            false,
            false,
            () -> Toast.makeText(this, "Configuração de tema", Toast.LENGTH_SHORT).show()
        ));
        
        settingItems.add(new SettingsAdapter.SettingItem(
            "Exportar Dados",
            "Salvar resultados de scan em arquivo",
            android.R.drawable.ic_menu_save,
            false,
            false,
            () -> Toast.makeText(this, "Exportar dados de scan", Toast.LENGTH_SHORT).show()
        ));
    }

    private void setupAboutItems() {
        aboutItems.clear();
        
        aboutItems.add(new AboutAdapter.AboutItem(
            "WiFi Bluetooth Network Scanner",
            "Versão 2.0 - Scanner completo de dispositivos\nDesenvolvido em Java para Android",
            android.R.drawable.ic_dialog_info,
            null
        ));
        
        aboutItems.add(new AboutAdapter.AboutItem(
            "Funcionalidades",
            "• Scanner WiFi com detalhes completos\n• Descoberta Bluetooth (Classic/LE)\n• Scanner de rede local (IP/MAC/Hostname)\n• Interface Material You moderna\n• Suporte tema escuro automático",
            android.R.drawable.ic_menu_agenda,
            null
        ));
        
        aboutItems.add(new AboutAdapter.AboutItem(
            "Compatibilidade",
            "Android 7.0+ (API 24) até Android 14 (API 34)\nArquiteturas: ARM, ARM64, x86, x86_64",
            android.R.drawable.ic_menu_info_details,
            null
        ));
        
        aboutItems.add(new AboutAdapter.AboutItem(
            "Permissões",
            "Location: Scanner WiFi/Bluetooth\nNetwork: Scanner de rede local\nBluetooth: Descoberta de dispositivos",
            android.R.drawable.ic_menu_preferences,
            null
        ));
        
        aboutItems.add(new AboutAdapter.AboutItem(
            "Desenvolvedor",
            "Criado com Material Design 3\nCódigo limpo e arquitetura moderna",
            android.R.drawable.ic_menu_myplaces,
            null
        ));
    }

    private void setupTabLayout() {
        tabLayout.addTab(tabLayout.newTab().setIcon(R.drawable.ic_wifi).setText("WiFi"));
        tabLayout.addTab(tabLayout.newTab().setIcon(R.drawable.ic_bluetooth).setText("Bluetooth"));
        tabLayout.addTab(tabLayout.newTab().setIcon(R.drawable.ic_network).setText("Rede"));
        tabLayout.addTab(tabLayout.newTab().setIcon(android.R.drawable.ic_dialog_dialer).setText("Celular"));
        tabLayout.addTab(tabLayout.newTab().setIcon(R.drawable.ic_settings).setText("Config"));
        tabLayout.addTab(tabLayout.newTab().setIcon(R.drawable.ic_about).setText("Sobre"));
        
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                currentTabPosition = tab.getPosition();
                switch (currentTabPosition) {
                    case 0: // WiFi
                        recyclerView.setAdapter(wifiAdapter);
                        swipeRefreshLayout.setEnabled(true);
                        break;
                    case 1: // Bluetooth
                        recyclerView.setAdapter(bluetoothDeviceAdapter);
                        swipeRefreshLayout.setEnabled(true);
                        break;
                    case 2: // Rede
                        recyclerView.setAdapter(networkDeviceAdapter);
                        swipeRefreshLayout.setEnabled(true);
                        break;
                    case 3: // Celular
                        recyclerView.setAdapter(cellTowerAdapter);
                        swipeRefreshLayout.setEnabled(true);
                        break;
                    case 4: // Configurações
                        recyclerView.setAdapter(settingsAdapter);
                        swipeRefreshLayout.setEnabled(false);
                        break;
                    case 5: // Sobre
                        recyclerView.setAdapter(aboutAdapter);
                        swipeRefreshLayout.setEnabled(false);
                        break;
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });
        
        // Seleciona a primeira aba por padrão
        recyclerView.setAdapter(wifiAdapter);
    }

    private void initializeManagers() {
        wifiManager = (WifiManager) getApplicationContext().getSystemService(Context.WIFI_SERVICE);
        bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        
        if (bluetoothAdapter == null) {
            Toast.makeText(this, "Bluetooth não é suportado neste dispositivo", Toast.LENGTH_LONG).show();
        }
    }

    private void checkPermissions() {
        String[] permissions = {
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION,
                Manifest.permission.BLUETOOTH_SCAN,
                Manifest.permission.BLUETOOTH_CONNECT,
                Manifest.permission.READ_PHONE_STATE
        };

        List<String> permissionsToRequest = new ArrayList<>();
        for (String permission : permissions) {
            if (ContextCompat.checkSelfPermission(this, permission) != PackageManager.PERMISSION_GRANTED) {
                permissionsToRequest.add(permission);
            }
        }

        if (!permissionsToRequest.isEmpty()) {
            ActivityCompat.requestPermissions(this, 
                    permissionsToRequest.toArray(new String[0]), 
                    PERMISSION_REQUEST_CODE);
        } else {
            startInitialScans();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSION_REQUEST_CODE) {
            boolean allPermissionsGranted = true;
            for (int result : grantResults) {
                if (result != PackageManager.PERMISSION_GRANTED) {
                    allPermissionsGranted = false;
                    break;
                }
            }
            
            if (allPermissionsGranted) {
                startInitialScans();
            } else {
                Toast.makeText(this, "Permissões necessárias para o funcionamento do app", Toast.LENGTH_LONG).show();
            }
        }
    }

    private void startInitialScans() {
        startWifiScan();
    }

    private void startWifiScan() {
        if (!wifiManager.isWifiEnabled()) {
            Toast.makeText(this, "WiFi está desabilitado", Toast.LENGTH_SHORT).show();
            swipeRefreshLayout.setRefreshing(false);
            return;
        }

        swipeRefreshLayout.setRefreshing(true);
        boolean success = wifiManager.startScan();
        if (!success) {
            scanFailure();
        }
    }

    private void startBluetoothScan() {
        if (bluetoothAdapter == null) {
            Toast.makeText(this, "Bluetooth não disponível", Toast.LENGTH_SHORT).show();
            swipeRefreshLayout.setRefreshing(false);
            return;
        }

        if (!bluetoothAdapter.isEnabled()) {
            Intent enableBtIntent = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
            bluetoothEnableLauncher.launch(enableBtIntent);
            swipeRefreshLayout.setRefreshing(false);
            return;
        }

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_SCAN) != PackageManager.PERMISSION_GRANTED) {
            Toast.makeText(this, "Permissão Bluetooth necessária", Toast.LENGTH_SHORT).show();
            swipeRefreshLayout.setRefreshing(false);
            return;
        }

        swipeRefreshLayout.setRefreshing(true);
        bluetoothDevices.clear();
        
        if (bluetoothAdapter.isDiscovering()) {
            bluetoothAdapter.cancelDiscovery();
        }
        
        bluetoothAdapter.startDiscovery();
        Toast.makeText(this, "Iniciando escaneamento Bluetooth...", Toast.LENGTH_SHORT).show();
    }

    private void startNetworkScan() {
        if (!wifiManager.isWifiEnabled()) {
            Toast.makeText(this, "WiFi está desabilitado", Toast.LENGTH_SHORT).show();
            swipeRefreshLayout.setRefreshing(false);
            return;
        }

        swipeRefreshLayout.setRefreshing(true);
        networkDevices.clear();
        networkDeviceAdapter.notifyDataSetChanged();
        networkScanner.startScan();
    }

    private void startCellularScan() {
        if (!checkCellularPermissions()) {
            Toast.makeText(this, "Permissões de localização e telefone são necessárias", Toast.LENGTH_SHORT).show();
            swipeRefreshLayout.setRefreshing(false);
            return;
        }

        swipeRefreshLayout.setRefreshing(true);
        cellTowers.clear();
        cellTowerAdapter.clearCellTowers();
        cellularScanner.startScan();
    }

    private boolean checkCellularPermissions() {
        return ContextCompat.checkSelfPermission(this, Manifest.permission.READ_PHONE_STATE) == PackageManager.PERMISSION_GRANTED &&
               ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED;
    }

    private void scanSuccess() {
        wifiScanResults.clear();
        wifiScanResults.addAll(wifiManager.getScanResults());
        wifiAdapter.notifyDataSetChanged();
        swipeRefreshLayout.setRefreshing(false);
        Toast.makeText(this, "Escaneamento WiFi concluído", Toast.LENGTH_SHORT).show();
    }

    private void scanFailure() {
        swipeRefreshLayout.setRefreshing(false);
        Toast.makeText(this, "Falha no escaneamento WiFi", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        IntentFilter wifiFilter = new IntentFilter();
        wifiFilter.addAction(WifiManager.SCAN_RESULTS_AVAILABLE_ACTION);
        registerReceiver(wifiScanReceiver, wifiFilter);

        IntentFilter bluetoothFilter = new IntentFilter();
        bluetoothFilter.addAction(BluetoothDevice.ACTION_FOUND);
        bluetoothFilter.addAction(BluetoothAdapter.ACTION_DISCOVERY_FINISHED);
        registerReceiver(bluetoothReceiver, bluetoothFilter);
    }

    @Override
    protected void onPause() {
        super.onPause();
        unregisterReceiver(wifiScanReceiver);
        unregisterReceiver(bluetoothReceiver);
        
        if (bluetoothAdapter != null && bluetoothAdapter.isDiscovering()) {
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_SCAN) == PackageManager.PERMISSION_GRANTED) {
                bluetoothAdapter.cancelDiscovery();
            }
        }
        
        // Parar scanner de rede
        if (networkScanner != null) {
            networkScanner.stopScan();
        }
    }
}
