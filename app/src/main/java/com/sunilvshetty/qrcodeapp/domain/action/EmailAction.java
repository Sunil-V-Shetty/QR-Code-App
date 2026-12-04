package com.sunilvshetty.qrcodeapp.domain.action;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

import com.sunilvshetty.qrcodeapp.QRCodeApp;
import com.sunilvshetty.qrcodeapp.R;
import com.sunilvshetty.qrcodeapp.AppUtils;
import com.sunilvshetty.qrcodeapp.domain.model.data.Data;
import com.sunilvshetty.qrcodeapp.domain.model.data.Email;

public class EmailAction extends Action {

    private static EmailAction INSTANCE;
    private EmailAction() {
        super(QRCodeApp.getStringGlobal(R.string.send_email, "Send email"), R.drawable.ic_baseline_alternate_email_24);
    }

    public static EmailAction getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new EmailAction();
        }
        return INSTANCE;
    }

    @Override
    public void performAction(Context context, Data data) {
        Intent intent = new Intent(Intent.ACTION_SENDTO);

        Email email;
        try {
            email = (Email) data;
        } catch (ClassCastException exc) {
            Toast.makeText(context, R.string.data_invalid, Toast.LENGTH_SHORT)
                    .show();
            return;
        }
        intent.putExtra(Intent.EXTRA_EMAIL, email.getAddress());
        intent.putExtra(Intent.EXTRA_SUBJECT, email.getSubject());
        intent.putExtra(Intent.EXTRA_TEXT, email.getBody());
        intent.setData(Uri.parse("mailto:"));
        if (AppUtils.launchIntentCheckAvailable(intent, context)) {
            context.startActivity(intent);
        } else {
            Toast.makeText(context, R.string.no_email_providers, Toast.LENGTH_SHORT).show();
        }
    }
}
