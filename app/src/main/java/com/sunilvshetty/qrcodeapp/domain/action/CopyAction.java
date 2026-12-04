package com.sunilvshetty.qrcodeapp.domain.action;

import android.content.Context;

import com.sunilvshetty.qrcodeapp.QRCodeApp;
import com.sunilvshetty.qrcodeapp.R;
import com.sunilvshetty.qrcodeapp.AppUtils;
import com.sunilvshetty.qrcodeapp.domain.model.data.Data;

public class CopyAction extends Action {
    private static Action INSTANCE;
    private CopyAction() {
        super(QRCodeApp.getStringGlobal(R.string.copy, "Copy"), null);
    }

    public static Action getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new CopyAction();
        }
        return INSTANCE;
    }

    @Override
    public void performAction(Context context, Data data) {
        AppUtils.copyToClipboard(context, data.getStringRepresentation());
    }

}
