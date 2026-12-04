package com.sunilvshetty.qrcodeapp.domain.action;

import android.content.Context;
import android.content.Intent;

import com.sunilvshetty.qrcodeapp.QRCodeApp;
import com.sunilvshetty.qrcodeapp.R;
import com.sunilvshetty.qrcodeapp.domain.model.data.Data;
import com.sunilvshetty.qrcodeapp.domain.model.data.GeoLocation;

public class ViewLocationAction extends Action {
    private static Action INSTANCE;
    private ViewLocationAction() {
        super(QRCodeApp.getStringGlobal(R.string.view_location, "View location in maps application"), R.drawable.ic_baseline_location_drop_24);
    }
    public static Action getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new ViewLocationAction();
        }
        return INSTANCE;
    }

    @Override
    public void performAction(Context context, Data data) {
        GeoLocation geo = (GeoLocation) data;
        Intent intent = new Intent(Intent.ACTION_VIEW, geo.getGeoUri());
        context.startActivity(intent);
    }
}
