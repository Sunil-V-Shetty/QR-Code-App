package com.sunilvshetty.qrcodeapp.domain.model.data.created;

import androidx.annotation.NonNull;

public interface ICreatedData {
    @NonNull
    String getQRData();

    default boolean isEmpty() {
        return getQRData().isEmpty();
    }
}
