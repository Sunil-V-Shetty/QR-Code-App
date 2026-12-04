package com.sunilvshetty.qrcodeapp.domain.action;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;

import com.sunilvshetty.qrcodeapp.QRCodeApp;
import com.sunilvshetty.qrcodeapp.R;
import com.sunilvshetty.qrcodeapp.domain.model.data.Data;
import com.sunilvshetty.qrcodeapp.domain.model.data.SMS;

public class CopySMSContentsAction extends Action {
    private static Action INSTANCE;
    private CopySMSContentsAction() {
        super(QRCodeApp.getStringGlobal(R.string.copy_sms_contents, "Copy SMS contents"), null);
    }

    public static Action getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new CopySMSContentsAction();
        }
        return INSTANCE;
    }

    @Override
    public void performAction(Context context, Data data) {
        ClipData clipData = ClipData.newPlainText(
                context.getString(R.string.contents),
                ((SMS)data).getContents()
        );
        ClipboardManager clipboard = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
        clipboard.setPrimaryClip(clipData);
    }
}
