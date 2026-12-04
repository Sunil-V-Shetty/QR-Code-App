package com.sunilvshetty.qrcodeapp.core.callback;

@FunctionalInterface
public interface CameraFailureCallback {
    void run(Exception e);
}
