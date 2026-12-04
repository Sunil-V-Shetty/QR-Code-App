package com.sunilvshetty.qrcodeapp.domain.action;

import android.content.Context;
import android.net.Uri;

import com.sunilvshetty.qrcodeapp.QRCodeApp;
import com.sunilvshetty.qrcodeapp.R;
import com.sunilvshetty.qrcodeapp.AppUtils;
import com.sunilvshetty.qrcodeapp.domain.model.data.Data;
import com.sunilvshetty.qrcodeapp.domain.model.data.URL;

public class URLAction extends Action {
    private static Action INSTANCE;

    private URLAction() {
        super(QRCodeApp.getStringGlobal(R.string.open_url, "Open URL"), R.drawable.ic_baseline_open_in_new_24);
    }

    public static Action getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new URLAction();
        }
        return INSTANCE;
    }

    @Override
    public void performAction(Context context, Data data) {

        URL url = (URL) data;
        Uri rawWebAddress = Uri.parse(url.getUrlAddress());

        Uri.Builder builder = rawWebAddress.buildUpon();
        if (rawWebAddress.getScheme() == null || rawWebAddress.getScheme().isEmpty()) {
            builder.scheme("http");
        }
        Uri webpage = builder.build();

        AppUtils.launchWebPageExternally(context, webpage);
    }

}
