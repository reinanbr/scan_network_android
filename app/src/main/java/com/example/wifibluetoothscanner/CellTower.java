package com.example.wifibluetoothscanner;

public class CellTower {
    private String operatorName;
    private String operatorCode;
    private String networkType; // 2G, 3G, 4G, 5G
    private int cellId;
    private int locationAreaCode;
    private int mobileCountryCode;
    private int mobileNetworkCode;
    private int signalStrength;
    private int frequency;
    private boolean isRegistered;
    private String cellType; // GSM, WCDMA, LTE, NR

    public CellTower() {
        this.operatorName = "Desconhecido";
        this.operatorCode = "000-00";
        this.networkType = "Desconhecido";
        this.cellId = -1;
        this.locationAreaCode = -1;
        this.mobileCountryCode = -1;
        this.mobileNetworkCode = -1;
        this.signalStrength = -1;
        this.frequency = -1;
        this.isRegistered = false;
        this.cellType = "Desconhecido";
    }

    // Getters e Setters
    public String getOperatorName() { return operatorName; }
    public void setOperatorName(String operatorName) { this.operatorName = operatorName; }

    public String getOperatorCode() { return operatorCode; }
    public void setOperatorCode(String operatorCode) { this.operatorCode = operatorCode; }

    public String getNetworkType() { return networkType; }
    public void setNetworkType(String networkType) { this.networkType = networkType; }

    public int getCellId() { return cellId; }
    public void setCellId(int cellId) { this.cellId = cellId; }

    public int getLocationAreaCode() { return locationAreaCode; }
    public void setLocationAreaCode(int locationAreaCode) { this.locationAreaCode = locationAreaCode; }

    public int getMobileCountryCode() { return mobileCountryCode; }
    public void setMobileCountryCode(int mobileCountryCode) { this.mobileCountryCode = mobileCountryCode; }

    public int getMobileNetworkCode() { return mobileNetworkCode; }
    public void setMobileNetworkCode(int mobileNetworkCode) { this.mobileNetworkCode = mobileNetworkCode; }

    public int getSignalStrength() { return signalStrength; }
    public void setSignalStrength(int signalStrength) { this.signalStrength = signalStrength; }

    public int getFrequency() { return frequency; }
    public void setFrequency(int frequency) { this.frequency = frequency; }

    public boolean isRegistered() { return isRegistered; }
    public void setRegistered(boolean registered) { this.isRegistered = registered; }

    public String getCellType() { return cellType; }
    public void setCellType(String cellType) { this.cellType = cellType; }

    public String getSignalQuality() {
        if (signalStrength >= -70) return "Excelente";
        else if (signalStrength >= -85) return "Bom";
        else if (signalStrength >= -100) return "Regular";
        else if (signalStrength >= -110) return "Fraco";
        else return "Muito Fraco";
    }

    public String getFrequencyBand() {
        if (frequency > 0) {
            if (frequency < 1000) return frequency + " MHz";
            else return (frequency / 1000.0) + " GHz";
        }
        return "Desconhecida";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        CellTower cellTower = (CellTower) obj;
        return cellId == cellTower.cellId && 
               locationAreaCode == cellTower.locationAreaCode &&
               mobileCountryCode == cellTower.mobileCountryCode &&
               mobileNetworkCode == cellTower.mobileNetworkCode;
    }

    @Override
    public int hashCode() {
        return cellId + locationAreaCode + mobileCountryCode + mobileNetworkCode;
    }
}
