package com.sunilvshetty.qrcodeapp.domain.action;

import android.content.Context;

import androidx.arch.core.util.Function;

import com.sunilvshetty.qrcodeapp.QRCodeApp;
import com.sunilvshetty.qrcodeapp.R;
import com.sunilvshetty.qrcodeapp.AppUtils;
import com.sunilvshetty.qrcodeapp.domain.model.data.Data;
import com.sunilvshetty.qrcodeapp.domain.model.data.Phone;

public class CopyPhoneAction extends PhoneAction{
    public CopyPhoneAction(Function<Data, Phone> phoneRetrievalMethod) {
        this(phoneRetrievalMethod, QRCodeApp.getStringGlobal(R.string.copy_phone_number, " Copy phone number"));
    }

    public CopyPhoneAction(Function<Data, Phone> phoneRetrievalMethod, String chipText) {
        super(chipText, null, phoneRetrievalMethod);
    }

    @Override
    public void performAction(Context context, Data data) {
        Phone phone = getPhone(data);
        AppUtils.copyToClipboard(context, phone.getStringRepresentation());
    }
}
