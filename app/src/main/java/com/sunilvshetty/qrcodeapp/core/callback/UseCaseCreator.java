package com.sunilvshetty.qrcodeapp.core.callback;

import androidx.camera.core.UseCase;

@FunctionalInterface
public interface UseCaseCreator {
    UseCase[] create();
}
