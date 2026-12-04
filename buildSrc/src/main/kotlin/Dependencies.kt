object Plugins {
    const val androidApplication = "com.android.application"
}

object Dependencies {
    const val appcompat = "androidx.appcompat:appcompat:${Versions.appcompat}"
    const val constraintLayout = "androidx.constraintlayout:constraintlayout:${Versions.constraintLayout}"
    const val navigationFragment = "androidx.navigation:navigation-fragment:${Versions.navigation}"
    const val navigationUi = "androidx.navigation:navigation-ui:${Versions.navigation}"
    const val legacySupportV4 = "androidx.legacy:legacy-support-v4:${Versions.legacySupportV4}"
    const val annotation = "androidx.annotation:annotation:${Versions.annotation}"
    const val preference = "androidx.preference:preference:${Versions.preference}"
    const val coordinatorLayout = "androidx.coordinatorlayout:coordinatorlayout:${Versions.coordinatorLayout}"
    const val material = "com.google.android.material:material:${Versions.material}"
    const val camera2 = "androidx.camera:camera-camera2:${Versions.cameraX}"
    const val cameraLifecycle = "androidx.camera:camera-lifecycle:${Versions.cameraX}"
    const val cameraView = "androidx.camera:camera-view:${Versions.cameraX}"
    const val mlKitBarcodeScanning = "com.google.android.gms:play-services-mlkit-barcode-scanning:${Versions.mlKitBarcodeScanning}"
    const val roomRuntime = "androidx.room:room-runtime:${Versions.room}"
    const val roomCompiler = "androidx.room:room-compiler:${Versions.room}"
    const val moshi = "com.squareup.moshi:moshi:${Versions.moshi}"
    const val zxingCore = "com.google.zxing:core:${Versions.zxing}"
    const val colorPickerView = "com.github.skydoves:colorpickerview:${Versions.colorPickerView}"
    const val ezVCard = "com.googlecode.ez-vcard:ez-vcard:${Versions.ezVCard}"
    const val materialIntro = "com.heinrichreimersoftware:material-intro:${Versions.materialIntro}"
    const val leakCanary = "com.squareup.leakcanary:leakcanary-android:${Versions.leakCanary}"
}

object Libs {
    const val androidGradlePlugin = "com.android.tools.build:gradle:${Versions.androidGradlePlugin}"
}
