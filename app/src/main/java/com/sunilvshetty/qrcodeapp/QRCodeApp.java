package com.sunilvshetty.qrcodeapp;

import android.app.Application;
import android.content.res.Resources;
import android.util.Log;

import androidx.annotation.StringRes;

import com.google.android.material.color.DynamicColors;

import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class QRCodeApp extends Application {
    public static final String TAG = "QRCodeApp";
    private static WeakReference<Resources> res;

    public static ExecutorService globalExService;

    static {
        int processors = Runtime.getRuntime().availableProcessors();
        globalExService = Executors.newFixedThreadPool(processors);
    }

    @Override
    public void onCreate() {
        super.onCreate();
        DynamicColors.applyToActivitiesIfAvailable(this);
        res = new WeakReference<>(getResources());
    }

    public static String getStringGlobal(@StringRes int resId, String fallback) {
        if (res != null && res.get() != null) {
            return res.get().getString(resId);
        } else {
            Log.e(TAG, "Warning: Resources invalid. String resources could not be obtained. Defaulting to fallback string");
            return fallback;
        }
    }

    public static String getStringGlobalWithArgs(@StringRes int resId, Object... formatArgs) {
        if (res != null && res.get() != null) {
            return res.get().getString(resId, formatArgs);
        } else {
            throw new IllegalAccessError("App context not available!!!!!");
        }
    }

}
