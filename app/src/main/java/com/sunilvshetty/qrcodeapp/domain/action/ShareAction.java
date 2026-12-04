package com.sunilvshetty.qrcodeapp.domain.action;

import android.content.Context;
import android.content.Intent;

import com.sunilvshetty.qrcodeapp.QRCodeApp;
import com.sunilvshetty.qrcodeapp.R;
import com.sunilvshetty.qrcodeapp.domain.model.data.Data;

public class ShareAction extends Action {
    private static Action INSTANCE;
    private ShareAction() {
        super(QRCodeApp.getStringGlobal(R.string.share, "Share"), R.drawable.ic_round_share_24);
    }
    public static Action getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new ShareAction();
        }
        return INSTANCE;
    }

    @Override
    public void performAction(Context context, Data data) {
        Intent intent = data.constructShareIntent();
        context.startActivity(intent);
    }
}
