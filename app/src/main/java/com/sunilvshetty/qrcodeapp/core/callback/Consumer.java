package com.sunilvshetty.qrcodeapp.core.callback;

@FunctionalInterface
public interface Consumer<T> {
    void accept(T t);
}
