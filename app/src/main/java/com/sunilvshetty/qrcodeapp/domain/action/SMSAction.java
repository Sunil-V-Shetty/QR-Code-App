package com.sunilvshetty.qrcodeapp.domain.action;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

import com.sunilvshetty.qrcodeapp.QRCodeApp;
import com.sunilvshetty.qrcodeapp.R;
import com.sunilvshetty.qrcodeapp.AppUtils;
import com.sunilvshetty.qrcodeapp.domain.model.data.Data;
import com.sunilvshetty.qrcodeapp.domain.model.data.SMS;

public class SMSAction extends Action {
    private static Action INSTANCE;
    public SMSAction() {
        super(QRCodeApp.getStringGlobal(R.string.start_sms, "Start message"), R.drawable.ic_baseline_sms_24);
    }

    public static Action getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new SMSAction();
        }
        return INSTANCE;
    }

    @Override
    public void performAction(Context context, Data data) {
        SMS sms = (SMS) data;

        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("smsto:" + sms.getRecipient()));
        intent.putExtra("sms_body", sms.getContents());
        if (!AppUtils.launchIntentCheckAvailable(intent, context)) {
            Toast.makeText(context, R.string.no_msg_app_found, Toast.LENGTH_SHORT).show();
        }
    }

}
