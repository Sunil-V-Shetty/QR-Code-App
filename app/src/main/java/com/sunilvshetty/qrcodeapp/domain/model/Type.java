package com.sunilvshetty.qrcodeapp.domain.model;

import androidx.room.Entity;

import com.sunilvshetty.qrcodeapp.QRCodeApp;
import com.sunilvshetty.qrcodeapp.R;
import com.sunilvshetty.qrcodeapp.domain.action.Action;
import com.sunilvshetty.qrcodeapp.domain.action.AddContactAction;
import com.sunilvshetty.qrcodeapp.domain.action.AddWiFiAction;
import com.sunilvshetty.qrcodeapp.domain.action.CallPhoneAction;
import com.sunilvshetty.qrcodeapp.domain.action.CopyAction;
import com.sunilvshetty.qrcodeapp.domain.action.CopyPasskeyAction;
import com.sunilvshetty.qrcodeapp.domain.action.CopyPhoneAction;
import com.sunilvshetty.qrcodeapp.domain.action.CopySMSContentsAction;
import com.sunilvshetty.qrcodeapp.domain.action.CopySMSRecipientAction;
import com.sunilvshetty.qrcodeapp.domain.action.CopySSIDAction;
import com.sunilvshetty.qrcodeapp.domain.action.EmailAction;
import com.sunilvshetty.qrcodeapp.domain.action.SMSAction;
import com.sunilvshetty.qrcodeapp.domain.action.URLAction;
import com.sunilvshetty.qrcodeapp.domain.action.ViewLocationAction;
import com.sunilvshetty.qrcodeapp.domain.model.data.Phone;
import com.google.mlkit.vision.barcode.common.Barcode;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
public class Type {
    private final List<Action> actions;
    private final String typeName;
    private final int typeInt;

    public static Type EMAIL;
    public static Type URL;
    public static Type CONTACT;
    public static Type UNKNOWN_OR_TEXT;
    public static Type WIFI;
    public static Type SMS;
    public static Type PHONE;
    public static Type GEOLOCATION;

    private Type(List<Action> actions, String typeName, int typeInt) {
        actions.add(0, CopyAction.getInstance());

        this.actions = actions;
        this.typeName = typeName;
        this.typeInt = typeInt;
    }

    public List<Action> getActions() {
        return actions;
    }

    public String getTypeName() {
        return typeName;
    }

    public int getTypeInt() {
        return typeInt;
    }

    public static Type getTypeFromCode(int barcodeValueType) {

        switch (barcodeValueType) {
            case Barcode.TYPE_EMAIL:
                return Type.EMAIL;
            case Barcode.TYPE_CONTACT_INFO:
                return Type.CONTACT;
            case Barcode.TYPE_URL:
                return Type.URL;
            case Barcode.TYPE_WIFI:
                return Type.WIFI;
            case Barcode.TYPE_SMS:
                return Type.SMS;
            case Barcode.TYPE_PHONE:
                return Type.PHONE;
            case Barcode.TYPE_GEO:
                return Type.GEOLOCATION;
            default:
                return Type.UNKNOWN_OR_TEXT;
        }
    }

    static {

        ArrayList<Action> emailActions = new ArrayList<>();
        emailActions.add(EmailAction.getInstance());
        EMAIL = new Type(emailActions, QRCodeApp.getStringGlobal(R.string.email, "Email"), Barcode.TYPE_EMAIL);

        ArrayList<Action> contactActions = new ArrayList<>();
        contactActions.add(AddContactAction.getInstance());
        CONTACT = new Type(contactActions, QRCodeApp.getStringGlobal(R.string.contact, "Contact"), Barcode.TYPE_CONTACT_INFO);

        ArrayList<Action> urlActions = new ArrayList<>();
        urlActions.add(URLAction.getInstance());
        URL = new Type(urlActions, QRCodeApp.getStringGlobal(R.string.url, "URL"), Barcode.TYPE_URL);

        ArrayList<Action> wifiActions = new ArrayList<>();
        wifiActions.add(CopySSIDAction.getInstance());
        wifiActions.add(CopyPasskeyAction.getInstance());
        wifiActions.add(AddWiFiAction.getInstance());
        WIFI = new Type(wifiActions, QRCodeApp.getStringGlobal(R.string.wifi, "Wi-Fi"), Barcode.TYPE_WIFI);

        ArrayList<Action> smsActions = new ArrayList<>();
        smsActions.add(CopySMSRecipientAction.getInstance());
        smsActions.add(CopySMSContentsAction.getInstance());
        smsActions.add(SMSAction.getInstance());
        SMS = new Type(smsActions, QRCodeApp.getStringGlobal(R.string.sms, "SMS"), Barcode.TYPE_SMS);

        ArrayList<Action> phoneActions = new ArrayList<>();
        phoneActions.add(new CopyPhoneAction(data -> (Phone) data));
        phoneActions.add(new CallPhoneAction(data -> (Phone) data));
        PHONE = new Type(phoneActions, QRCodeApp.getStringGlobal(R.string.phone_number, "Phone number"), Barcode.TYPE_PHONE);

        ArrayList<Action> locationActions = new ArrayList<>();
        locationActions.add(ViewLocationAction.getInstance());
        GEOLOCATION = new Type(locationActions, QRCodeApp.getStringGlobal(R.string.geolocation, "Geolocation"), Barcode.TYPE_GEO);

        UNKNOWN_OR_TEXT = new Type(new ArrayList<>(), QRCodeApp.getStringGlobal(R.string.text, "Text"), Barcode.TYPE_TEXT);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Type type = (Type) o;
        return typeInt == type.typeInt &&
                typeName.equals(type.typeName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(typeName, typeInt);
    }
}
