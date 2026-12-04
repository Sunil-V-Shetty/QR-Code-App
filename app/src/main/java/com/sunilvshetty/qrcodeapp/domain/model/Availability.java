package com.sunilvshetty.qrcodeapp.domain.model;

import static com.sunilvshetty.qrcodeapp.domain.model.Availability.OFF;
import static com.sunilvshetty.qrcodeapp.domain.model.Availability.ON;
import static com.sunilvshetty.qrcodeapp.domain.model.Availability.UNAVAILABLE;

import androidx.annotation.IntDef;

@IntDef({ON, OFF, UNAVAILABLE})
public @interface Availability {
    int ON = 1;
    int OFF = 0;
    int UNAVAILABLE = -1;
}
