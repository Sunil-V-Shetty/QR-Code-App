package com.sunilvshetty.qrcodeapp.presentation.viewmodel;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.sunilvshetty.qrcodeapp.domain.model.CodeAnalyzer;
import com.sunilvshetty.qrcodeapp.domain.model.ScanningWrapper;
import com.google.mlkit.common.MlKitException;

import com.google.mlkit.vision.barcode.common.Barcode;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class ScanViewModel extends AndroidViewModel {
    private final MutableLiveData<Boolean> modelDownloaded;
    private final CodeAnalyzer codeAnalyzer;

    private final MutableLiveData<Set<ScanningWrapper>> codes;
    private MutableLiveData<Boolean> batchScanEnabled;
    private MutableLiveData<Integer> numberOfCodesScanned;

    public ScanViewModel(Application app) {
        super(app);

        modelDownloaded = new MutableLiveData<>();
        modelDownloaded.setValue(true);

        codes = new MutableLiveData<>();
        codes.setValue(Collections.synchronizedSet(new HashSet<>()));

        batchScanEnabled = new MutableLiveData<>();
        batchScanEnabled.setValue(false);

        numberOfCodesScanned = new MutableLiveData<>();
        numberOfCodesScanned.setValue(0);

        codeAnalyzer = new CodeAnalyzer(
                barcodes -> {
                    if (barcodes.size() > 0) {
                        scanBarcodes(barcodes);
                    }
                },
                (e) -> {
                    if (e instanceof MlKitException) {

                        modelDownloaded.setValue(false);
                    }
                }
        );

    }

    public MutableLiveData<Set<ScanningWrapper>> getCodes() {
        return codes;
    }

    public LiveData<Boolean> getModelDownloaded() {
        return modelDownloaded;
    }

    public CodeAnalyzer getCodeAnalyzer() {
        return codeAnalyzer;
    }

    public LiveData<Boolean> getBatchScanEnabledLiveData() {
        return batchScanEnabled;
    }

    public boolean getBatchScanEnabled() {
        return batchScanEnabled.getValue();
    }

    public void setBatchScanEnabled(boolean batchScanEnabled) {
        this.batchScanEnabled.setValue(batchScanEnabled);
    }

    public LiveData<Integer> getNumberOfCodesScannedLiveData() {
        return numberOfCodesScanned;
    }

    public int getNumberOfCodesScanned() {
        return numberOfCodesScanned.getValue();
    }

    public void scanBarcodes(Iterable<Barcode> barcodes) {
        boolean changed = false;
        for (Barcode barcode: barcodes) {
            ScanningWrapper scanningWrapper = new ScanningWrapper(barcode, (instance) -> {
                if (codes.getValue() != null) {
                    codes.getValue().remove(instance);
                }
            });
            assert codes.getValue() != null;
            codes.getValue().add(scanningWrapper);
            changed = true;
        }

        if (changed) {

            codes.setValue(codes.getValue());
            numberOfCodesScanned.setValue(codes.getValue().size());
        }
    }

}
