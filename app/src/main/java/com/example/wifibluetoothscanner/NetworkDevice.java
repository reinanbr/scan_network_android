package com.example.wifibluetoothscanner;

public class NetworkDevice {
    private String ipAddress;
    private String macAddress;
    private String hostname;
    private String vendor;
    private boolean isReachable;
    private long responseTime;

    public NetworkDevice(String ipAddress) {
        this.ipAddress = ipAddress;
        this.macAddress = "Desconhecido";
        this.hostname = "Desconhecido";
        this.vendor = "Desconhecido";
        this.isReachable = false;
        this.responseTime = -1;
    }

    // Getters e Setters
    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getMacAddress() {
        return macAddress;
    }

    public void setMacAddress(String macAddress) {
        this.macAddress = macAddress;
    }

    public String getHostname() {
        return hostname;
    }

    public void setHostname(String hostname) {
        this.hostname = hostname;
    }

    public String getVendor() {
        return vendor;
    }

    public void setVendor(String vendor) {
        this.vendor = vendor;
    }

    public boolean isReachable() {
        return isReachable;
    }

    public void setReachable(boolean reachable) {
        this.isReachable = reachable;
    }

    public long getResponseTime() {
        return responseTime;
    }

    public void setResponseTime(long responseTime) {
        this.responseTime = responseTime;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        NetworkDevice that = (NetworkDevice) obj;
        return ipAddress.equals(that.ipAddress);
    }

    @Override
    public int hashCode() {
        return ipAddress.hashCode();
    }
}
