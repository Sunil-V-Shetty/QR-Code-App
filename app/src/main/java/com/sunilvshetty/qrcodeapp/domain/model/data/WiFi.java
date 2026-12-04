package com.sunilvshetty.qrcodeapp.domain.model.data;

import android.content.Context;

import androidx.annotation.NonNull;

import com.sunilvshetty.qrcodeapp.QRCodeApp;
import com.sunilvshetty.qrcodeapp.R;
import com.sunilvshetty.qrcodeapp.AppUtils;
import com.sunilvshetty.qrcodeapp.domain.exception.NetworkInvalidException;
import com.google.mlkit.vision.barcode.common.Barcode;

import java.util.Objects;

public class WiFi extends Data {
    private final String ssid;
    private final String password;
    @Barcode.WiFi.EncryptionType
    private final int encryptionType;

    public WiFi(String ssid, String password, int encryptionType) {
        this.ssid = ssid;
        this.password = password;
        this.encryptionType = encryptionType;
    }

    public WiFi(Barcode.WiFi otherWiFi) {
        this(otherWiFi.getSsid(), otherWiFi.getPassword(), otherWiFi.getEncryptionType());
    }

    public String getSsid() {
        return ssid;
    }

    public String getPassword() {
        return password;
    }

    @Barcode.WiFi.EncryptionType
    public int getEncryptionType() {
        return encryptionType;
    }

    public void connect(Context context) throws NetworkInvalidException {
        AppUtils.addWiFiCompat(this, context);
    }

    @NonNull
    @Override
    public String getStringRepresentation() {
        StringBuilder text = new StringBuilder().append(QRCodeApp.getStringGlobal(R.string.wifi, "Wi-Fi"))
                .append("\n")
                .append(QRCodeApp.getStringGlobal(R.string.ssid, "Wi-Fi SSID"))
                .append(": ")
                .append(ssid)
                .append("\n");
        if (encryptionType != Barcode.WiFi.TYPE_OPEN) {
            text.append(QRCodeApp.getStringGlobal(R.string.password, "Wi-Fi password"))
                    .append(": ")
                    .append(password)
                    .append("\n");
        }
        text.append(QRCodeApp.getStringGlobal(R.string.encryption_type, "Encryption type"))
                .append(": ");
        switch (encryptionType) {
            case Barcode.WiFi.TYPE_OPEN:
                text.append(QRCodeApp.getStringGlobal(R.string.open_network, "Open"));
                break;
            case Barcode.WiFi.TYPE_WPA:
                text.append("WPA");
                break;
            case Barcode.WiFi.TYPE_WEP:
                text.append("WEP");
                break;
        }
        return text.toString();
    }

    @Override
    public String getSummary() {
        return ssid;
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        WiFi wiFi = (WiFi) o;
        return encryptionType == wiFi.encryptionType &&
                ssid.equals(wiFi.ssid) &&
                password.equals(wiFi.password);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ssid, password, encryptionType);
    }

    @Override
    public boolean isEmpty() {
        return ssid.isEmpty() && password.isEmpty();
    }
}
