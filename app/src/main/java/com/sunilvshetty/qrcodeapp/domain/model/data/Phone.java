package com.sunilvshetty.qrcodeapp.domain.model.data;

import androidx.annotation.NonNull;

import com.sunilvshetty.qrcodeapp.QRCodeApp;
import com.sunilvshetty.qrcodeapp.R;
import com.sunilvshetty.qrcodeapp.domain.exception.InvalidTypeException;
import com.google.mlkit.vision.barcode.common.Barcode;

import java.util.Objects;

public class Phone extends Data {
    private final String number;
    @Barcode.Phone.FormatType
    private final int type;

    public String getNumber() {
        return number;
    }

    public int getType() {
        return type;
    }

    private String getTypeString() {
        switch (type) {
            case Barcode.Phone.TYPE_HOME: return QRCodeApp.getStringGlobal(R.string.home, "Home");
            case Barcode.Phone.TYPE_MOBILE: return QRCodeApp.getStringGlobal(R.string.mobile, "Mobile");
            case Barcode.Phone.TYPE_FAX: return QRCodeApp.getStringGlobal(R.string.fax, "Fax");
            case Barcode.Phone.TYPE_WORK: return QRCodeApp.getStringGlobal(R.string.work, "Work");
            case Barcode.Phone.TYPE_UNKNOWN: return QRCodeApp.getStringGlobal(R.string.unknown, "Unknown");
            default:
                throw new InvalidTypeException("No type int: " + type);
        }
    }

    private Phone(String number, int type) {
        this.number = number;
        this.type = type;
    }

    public Phone(Barcode.Phone phone) {
        this(phone.getNumber(), phone.getType());
    }

    @NonNull
    @Override
    public String getStringRepresentation() {

        return number + " (" + getTypeString() + ")";
    }

    @Override
    public boolean isEmpty() {
        return number.isEmpty();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Phone phone = (Phone) o;
        return type == phone.type &&
                number.equals(phone.number);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), number, type);
    }
}
