package com.sunilvshetty.qrcodeapp.core.callback;

import android.view.View;

public abstract class ManualResetViewClickListener implements View.OnClickListener {
    private boolean enabled = true;

    @Override
    public final void onClick(View v) {

        if (!enabled) {
            return;
        }
        enabled = false;

        onSingleClick(v);
    }

    public abstract void onSingleClick(View v);

    public final void resetListener() {
        enabled = true;
    }

    public final Callback getResetCallback() {
        return this::resetListener;
    }
}
