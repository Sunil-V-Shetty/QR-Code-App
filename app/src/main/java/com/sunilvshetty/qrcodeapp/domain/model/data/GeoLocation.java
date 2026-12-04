package com.sunilvshetty.qrcodeapp.domain.model.data;

import android.net.Uri;

import androidx.annotation.NonNull;

import com.sunilvshetty.qrcodeapp.QRCodeApp;
import com.sunilvshetty.qrcodeapp.R;

public class GeoLocation extends Data {

    public final double lat;
    public final double lng;

    public GeoLocation(double lat, double lng) {
        this.lat = lat;
        this.lng = lng;
    }

    @NonNull
    @Override
    public String getStringRepresentation() {
        return QRCodeApp.getStringGlobalWithArgs(R.string.geo_template, lat, lng);
    }

    @Override
    public boolean isEmpty() {

        return false;
    }

    public Uri getGeoUri() {
        return Uri.parse("geo:" + lat + "," + lng);
    }
}
