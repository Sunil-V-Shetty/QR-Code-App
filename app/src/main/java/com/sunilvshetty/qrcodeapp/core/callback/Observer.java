package com.sunilvshetty.qrcodeapp.core.callback;

@FunctionalInterface
public interface Observer<T> {
    void valueChanged(T newValue);
}
