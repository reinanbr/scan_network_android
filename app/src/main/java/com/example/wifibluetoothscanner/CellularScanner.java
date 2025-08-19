package com.example.wifibluetoothscanner;

import android.annotation.SuppressLint;
import android.content.Context;
import android.telephony.CellInfo;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellInfoNr;
import android.telephony.CellLocation;
import android.telephony.TelephonyManager;
import android.telephony.gsm.GsmCellLocation;
import android.telephony.cdma.CdmaCellLocation;
import android.os.Build;
import android.Manifest;
import android.content.pm.PackageManager;
import androidx.core.app.ActivityCompat;

import java.util.ArrayList;
import java.util.List;

public class CellularScanner {
    private TelephonyManager telephonyManager;
    private Context context;
    private OnCellTowersFoundListener listener;

    public interface OnCellTowersFoundListener {
        void onCellTowersFound(List<CellTower> cellTowers);
        void onScanError(String error);
    }

    public CellularScanner(Context context) {
        this.context = context;
        this.telephonyManager = (TelephonyManager) context.getSystemService(Context.TELEPHONY_SERVICE);
    }

    public void setOnCellTowersFoundListener(OnCellTowersFoundListener listener) {
        this.listener = listener;
    }

    @SuppressLint("MissingPermission")
    public void startScan() {
        if (!checkPermissions()) {
            if (listener != null) {
                listener.onScanError("Permissões necessárias não concedidas");
            }
            return;
        }

        List<CellTower> cellTowers = new ArrayList<>();

        try {
            // Informações da célula atual
            CellTower currentCell = getCurrentCellInfo();
            if (currentCell != null) {
                cellTowers.add(currentCell);
            }

            // Células vizinhas (API moderna)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
                List<CellInfo> allCellInfo = telephonyManager.getAllCellInfo();
                if (allCellInfo != null) {
                    for (CellInfo cellInfo : allCellInfo) {
                        CellTower tower = parseCellInfo(cellInfo);
                        if (tower != null && !cellTowers.contains(tower)) {
                            cellTowers.add(tower);
                        }
                    }
                }
            }

            if (listener != null) {
                listener.onCellTowersFound(cellTowers);
            }

        } catch (SecurityException e) {
            if (listener != null) {
                listener.onScanError("Permissão negada: " + e.getMessage());
            }
        } catch (Exception e) {
            if (listener != null) {
                listener.onScanError("Erro ao escanear células: " + e.getMessage());
            }
        }
    }

    @SuppressLint("MissingPermission")
    private CellTower getCurrentCellInfo() {
        try {
            CellTower tower = new CellTower();
            
            // Informações básicas da operadora
            String operatorName = telephonyManager.getNetworkOperatorName();
            String operatorCode = telephonyManager.getNetworkOperator();
            
            if (operatorName != null && !operatorName.isEmpty()) {
                tower.setOperatorName(operatorName);
            }
            
            if (operatorCode != null && operatorCode.length() >= 5) {
                tower.setOperatorCode(operatorCode.substring(0, 3) + "-" + operatorCode.substring(3));
                tower.setMobileCountryCode(Integer.parseInt(operatorCode.substring(0, 3)));
                tower.setMobileNetworkCode(Integer.parseInt(operatorCode.substring(3)));
            }

            // Tipo de rede
            int networkType = telephonyManager.getNetworkType();
            tower.setNetworkType(getNetworkTypeName(networkType));

            // Localização da célula
            CellLocation cellLocation = telephonyManager.getCellLocation();
            if (cellLocation instanceof GsmCellLocation) {
                GsmCellLocation gsmLocation = (GsmCellLocation) cellLocation;
                tower.setCellId(gsmLocation.getCid());
                tower.setLocationAreaCode(gsmLocation.getLac());
                tower.setCellType("GSM/UMTS");
            } else if (cellLocation instanceof CdmaCellLocation) {
                CdmaCellLocation cdmaLocation = (CdmaCellLocation) cellLocation;
                tower.setCellId(cdmaLocation.getBaseStationId());
                tower.setLocationAreaCode(cdmaLocation.getNetworkId());
                tower.setCellType("CDMA");
            }

            tower.setRegistered(true);
            return tower;

        } catch (Exception e) {
            return null;
        }
    }

    private CellTower parseCellInfo(CellInfo cellInfo) {
        if (cellInfo == null) return null;

        CellTower tower = new CellTower();
        tower.setRegistered(cellInfo.isRegistered());

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
            if (cellInfo instanceof CellInfoGsm) {
                CellInfoGsm gsmInfo = (CellInfoGsm) cellInfo;
                tower.setCellId(gsmInfo.getCellIdentity().getCid());
                tower.setLocationAreaCode(gsmInfo.getCellIdentity().getLac());
                tower.setMobileCountryCode(gsmInfo.getCellIdentity().getMcc());
                tower.setMobileNetworkCode(gsmInfo.getCellIdentity().getMnc());
                tower.setSignalStrength(gsmInfo.getCellSignalStrength().getDbm());
                tower.setCellType("GSM");
                tower.setNetworkType("2G");
                
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                    tower.setFrequency(gsmInfo.getCellIdentity().getArfcn());
                }

            } else if (cellInfo instanceof CellInfoWcdma) {
                CellInfoWcdma wcdmaInfo = (CellInfoWcdma) cellInfo;
                tower.setCellId(wcdmaInfo.getCellIdentity().getCid());
                tower.setLocationAreaCode(wcdmaInfo.getCellIdentity().getLac());
                tower.setMobileCountryCode(wcdmaInfo.getCellIdentity().getMcc());
                tower.setMobileNetworkCode(wcdmaInfo.getCellIdentity().getMnc());
                tower.setSignalStrength(wcdmaInfo.getCellSignalStrength().getDbm());
                tower.setCellType("WCDMA");
                tower.setNetworkType("3G");

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                    tower.setFrequency(wcdmaInfo.getCellIdentity().getUarfcn());
                }

            } else if (cellInfo instanceof CellInfoLte) {
                CellInfoLte lteInfo = (CellInfoLte) cellInfo;
                tower.setCellId(lteInfo.getCellIdentity().getCi());
                tower.setLocationAreaCode(lteInfo.getCellIdentity().getTac());
                tower.setMobileCountryCode(lteInfo.getCellIdentity().getMcc());
                tower.setMobileNetworkCode(lteInfo.getCellIdentity().getMnc());
                tower.setSignalStrength(lteInfo.getCellSignalStrength().getDbm());
                tower.setCellType("LTE");
                tower.setNetworkType("4G");

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                    tower.setFrequency(lteInfo.getCellIdentity().getEarfcn());
                }

            } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q && cellInfo instanceof CellInfoNr) {
                CellInfoNr nrInfo = (CellInfoNr) cellInfo;
                // API para 5G (Android 10+)
                tower.setCellType("NR");
                tower.setNetworkType("5G");
                tower.setSignalStrength(nrInfo.getCellSignalStrength().getDbm());
                tower.setRegistered(nrInfo.isRegistered());
            }
        }

        // Obter nome da operadora via MCC/MNC
        if (tower.getMobileCountryCode() > 0 && tower.getMobileNetworkCode() > 0) {
            String operatorName = getOperatorName(tower.getMobileCountryCode(), tower.getMobileNetworkCode());
            if (operatorName != null) {
                tower.setOperatorName(operatorName);
                tower.setOperatorCode(String.format("%03d-%02d", tower.getMobileCountryCode(), tower.getMobileNetworkCode()));
            }
        }

        return tower;
    }

    private String getNetworkTypeName(int networkType) {
        switch (networkType) {
            case TelephonyManager.NETWORK_TYPE_GPRS:
            case TelephonyManager.NETWORK_TYPE_EDGE:
            case TelephonyManager.NETWORK_TYPE_GSM:
                return "2G";
            case TelephonyManager.NETWORK_TYPE_UMTS:
            case TelephonyManager.NETWORK_TYPE_HSDPA:
            case TelephonyManager.NETWORK_TYPE_HSUPA:
            case TelephonyManager.NETWORK_TYPE_HSPA:
            case TelephonyManager.NETWORK_TYPE_HSPAP:
                return "3G";
            case TelephonyManager.NETWORK_TYPE_LTE:
                return "4G";
            default:
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    if (networkType == TelephonyManager.NETWORK_TYPE_NR) {
                        return "5G";
                    }
                }
                return "Desconhecido";
        }
    }

    private String getOperatorName(int mcc, int mnc) {
        // Principais operadoras brasileiras
        if (mcc == 724) { // Brasil
            switch (mnc) {
                case 2:
                case 3:
                case 4: return "TIM";
                case 5: return "Claro";
                case 6:
                case 10:
                case 11: return "Vivo";
                case 16:
                case 17: return "Oi";
                case 18: return "Sercomtel";
                case 23: return "Algar";
                case 54: return "Porto Seguro";
                case 99: return "Datora";
                default: return "Operadora " + mcc + "-" + mnc;
            }
        }
        return "Operadora " + mcc + "-" + mnc;
    }

    private boolean checkPermissions() {
        return ActivityCompat.checkSelfPermission(context, Manifest.permission.READ_PHONE_STATE) == PackageManager.PERMISSION_GRANTED &&
               ActivityCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED;
    }
}
