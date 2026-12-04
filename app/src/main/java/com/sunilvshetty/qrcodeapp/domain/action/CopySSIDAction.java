package com.sunilvshetty.qrcodeapp.domain.action;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;

import com.sunilvshetty.qrcodeapp.QRCodeApp;
import com.sunilvshetty.qrcodeapp.R;
import com.sunilvshetty.qrcodeapp.domain.model.data.Data;
import com.sunilvshetty.qrcodeapp.domain.model.data.WiFi;

public class CopySSIDAction extends Action {
    private static Action INSTANCE;
    private CopySSIDAction() {
        super(QRCodeApp.getStringGlobal(R.string.copy_ssid, "Copy SSID"), null);
    }

    public static Action getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new CopySSIDAction();
        }
        return INSTANCE;
    }

    @Override
    public void performAction(Context context, Data data) {
        ClipData clipData = ClipData.newPlainText(
                context.getString(R.string.ssid),
                ((WiFi)data).getSsid()
        );
        ClipboardManager clipboard = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
        clipboard.setPrimaryClip(clipData);
    }
}
