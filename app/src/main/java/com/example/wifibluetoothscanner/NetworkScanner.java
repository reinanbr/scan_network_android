package com.example.wifibluetoothscanner;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.AsyncTask;
import android.text.format.Formatter;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class NetworkScanner {

    public interface NetworkScanCallback {
        void onDeviceFound(NetworkDevice device);
        void onScanCompleted(List<NetworkDevice> devices);
        void onScanStarted();
    }

    private Context context;
    private NetworkScanCallback callback;
    private ExecutorService executorService;
    private List<NetworkDevice> foundDevices;

    public NetworkScanner(Context context, NetworkScanCallback callback) {
        this.context = context;
        this.callback = callback;
        this.foundDevices = new ArrayList<>();
    }

    public void startScan() {
        foundDevices.clear();
        
        if (callback != null) {
            callback.onScanStarted();
        }

        // Obter a rede atual
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(Context.WIFI_SERVICE);
        WifiInfo wifiInfo = wifiManager.getConnectionInfo();
        int ipAddress = wifiInfo.getIpAddress();
        
        if (ipAddress == 0) {
            if (callback != null) {
                callback.onScanCompleted(foundDevices);
            }
            return;
        }

        // Converter para formato string
        String currentIp = Formatter.formatIpAddress(ipAddress);
        String subnet = getSubnet(currentIp);

        // Criar thread pool para scan paralelo
        executorService = Executors.newFixedThreadPool(50);

        // Escanear todos os IPs da subnet (192.168.1.1 - 192.168.1.254)
        for (int i = 1; i <= 254; i++) {
            final String targetIp = subnet + "." + i;
            
            executorService.submit(new Runnable() {
                @Override
                public void run() {
                    pingHost(targetIp);
                }
            });
        }

        // Aguardar conclusão e fechar
        executorService.shutdown();
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    if (executorService.awaitTermination(10, TimeUnit.SECONDS)) {
                        // Scan concluído
                        if (callback != null) {
                            callback.onScanCompleted(foundDevices);
                        }
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    private String getSubnet(String ip) {
        String[] parts = ip.split("\\.");
        return parts[0] + "." + parts[1] + "." + parts[2];
    }

    private void pingHost(String ip) {
        try {
            InetAddress address = InetAddress.getByName(ip);
            long startTime = System.currentTimeMillis();
            
            boolean reachable = address.isReachable(1000); // 1 segundo timeout
            
            if (reachable) {
                long responseTime = System.currentTimeMillis() - startTime;
                
                NetworkDevice device = new NetworkDevice(ip);
                device.setReachable(true);
                device.setResponseTime(responseTime);
                
                // Tentar obter hostname
                try {
                    String hostname = address.getCanonicalHostName();
                    if (!hostname.equals(ip)) {
                        device.setHostname(hostname);
                    }
                } catch (Exception e) {
                    // Ignorar se não conseguir obter hostname
                }

                // Tentar obter MAC address
                String macAddress = getMacAddress(ip);
                if (macAddress != null && !macAddress.isEmpty()) {
                    device.setMacAddress(macAddress);
                    device.setVendor(getVendorFromMac(macAddress));
                }

                synchronized (foundDevices) {
                    foundDevices.add(device);
                }

                if (callback != null) {
                    callback.onDeviceFound(device);
                }
            }
        } catch (Exception e) {
            // Host não alcançável ou erro
        }
    }

    private String getMacAddress(String ip) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("/proc/net/arp"));
            String line;
            
            while ((line = br.readLine()) != null) {
                String[] tokens = line.split("[ ]+");
                if (tokens.length >= 4 && tokens[0].equals(ip)) {
                    String mac = tokens[3];
                    if (!mac.equals("00:00:00:00:00:00")) {
                        br.close();
                        return mac.toUpperCase();
                    }
                }
            }
            br.close();
        } catch (IOException e) {
            // Ignorar erro
        }
        return null;
    }

    private String getVendorFromMac(String macAddress) {
        if (macAddress == null || macAddress.length() < 8) {
            return "Desconhecido";
        }

        String oui = macAddress.substring(0, 8).replace(":", "");
        
        // Alguns OUIs conhecidos (lista simplificada)
        switch (oui.toUpperCase()) {
            case "00:00:00": return "Xerox";
            case "00:50:56": return "VMware";
            case "00:0C:29": return "VMware";
            case "08:00:27": return "VirtualBox";
            case "52:54:00": return "QEMU";
            case "00:16:3E": return "Xen";
            case "AC:DE:48": return "Universal Global";
            case "00:15:5D": return "Microsoft";
            case "00:1B:21": return "Intel";
            case "28:D2:44": return "Xiaomi";
            case "A4:77:33": return "Samsung";
            case "DC:A6:32": return "Raspberry Pi";
            case "B8:27:EB": return "Raspberry Pi";
            default: return "Desconhecido";
        }
    }

    public void stopScan() {
        if (executorService != null && !executorService.isShutdown()) {
            executorService.shutdownNow();
        }
    }
}
