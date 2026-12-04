package com.sunilvshetty.qrcodeapp.domain.action;

import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.arch.core.util.Function;

import com.sunilvshetty.qrcodeapp.domain.model.data.Data;
import com.sunilvshetty.qrcodeapp.domain.model.data.Phone;

public abstract class PhoneAction extends Action {
    private final Function<Data, Phone> phoneRetrievalMethod;
    public PhoneAction(String actionText, @DrawableRes @Nullable Integer icon, Function<Data, Phone> phoneRetrievalMethod) {
        super(actionText, icon);
        this.phoneRetrievalMethod = phoneRetrievalMethod;
    }

    protected Phone getPhone(Data data) {
        return phoneRetrievalMethod.apply(data);
    }
}
