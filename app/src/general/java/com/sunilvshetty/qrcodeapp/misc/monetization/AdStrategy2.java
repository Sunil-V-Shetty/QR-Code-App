package com.sunilvshetty.qrcodeapp.misc.monetization;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

import androidx.arch.core.util.Function;

import com.sunilvshetty.qrcodeapp.core.callback.Callback;

public class AdStrategy2 {

    private AdStrategy2() {  }

    public static AdStrategy2 getInstance(Context appCtx) {
        return new AdStrategy2();
    }

    public void initialize() {  }

    public void loadAdView(Function<Integer, View> findViewByIdProducer) {  }

    public void addAdViewTo(ViewGroup parent) {}

    public void loadRewardedAdVideo(Activity activity, View root, Callback resetCallback) {  }

    @Deprecated
    public void initialiseRewardedAds(Activity activity, View root) {  }

}
