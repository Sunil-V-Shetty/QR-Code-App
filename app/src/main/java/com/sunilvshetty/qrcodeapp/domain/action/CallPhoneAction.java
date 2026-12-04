package com.sunilvshetty.qrcodeapp.domain.action;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

import androidx.arch.core.util.Function;

import com.sunilvshetty.qrcodeapp.QRCodeApp;
import com.sunilvshetty.qrcodeapp.R;
import com.sunilvshetty.qrcodeapp.domain.model.data.Data;
import com.sunilvshetty.qrcodeapp.domain.model.data.Phone;

public class CallPhoneAction extends PhoneAction {
    public CallPhoneAction(Function<Data, Phone> phoneRetrievalMethod) {
        this(phoneRetrievalMethod, QRCodeApp.getStringGlobal(R.string.call_number, "Call number"));
    }

    public CallPhoneAction(Function<Data, Phone> phoneRetrievalMethod, String chipText) {
        super(chipText, R.drawable.ic_baseline_call_24, phoneRetrievalMethod);
    }

    @Override
    public void performAction(Context context, Data data) {

        Phone phone = getPhone(data);
        Intent intent = new Intent(Intent.ACTION_DIAL);
        String telProtocol = "tel:" + phone.getNumber();
        intent.setData(Uri.parse(telProtocol));
        context.startActivity(intent);
    }
}
