package com.sunilvshetty.qrcodeapp.core.callback;

import android.os.SystemClock;
import android.view.View;

public abstract class SafeViewClickListener implements View.OnClickListener{
    private long lastTimeClicked = SystemClock.elapsedRealtime();
    private long interval;

    public SafeViewClickListener(long interval) {
        this.interval = interval;
    }

    @Override
    public void onClick(View v) {

        if ((SystemClock.elapsedRealtime() - lastTimeClicked ) < interval) {
            return;
        }
        lastTimeClicked = SystemClock.elapsedRealtime();
    }

    public void setInterval(long interval) {
        this.interval = interval;
    }
}
