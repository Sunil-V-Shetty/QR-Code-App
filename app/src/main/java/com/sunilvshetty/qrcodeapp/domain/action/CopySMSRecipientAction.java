package com.sunilvshetty.qrcodeapp.domain.action;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;

import com.sunilvshetty.qrcodeapp.QRCodeApp;
import com.sunilvshetty.qrcodeapp.R;
import com.sunilvshetty.qrcodeapp.domain.model.data.Data;
import com.sunilvshetty.qrcodeapp.domain.model.data.SMS;

public class CopySMSRecipientAction extends Action {
    private static Action INSTANCE;
    private CopySMSRecipientAction() {
        super(QRCodeApp.getStringGlobal(R.string.copy_sms_recipient, "Copy recipient"), null);
    }

    public static Action getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new CopySMSRecipientAction();
        }
        return INSTANCE;
    }

    @Override
    public void performAction(Context context, Data data) {
        ClipData clipData = ClipData.newPlainText(
                context.getString(R.string.recipient),
                ((SMS)data).getRecipient()
        );
        ClipboardManager clipboard = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
        clipboard.setPrimaryClip(clipData);
    }
}
