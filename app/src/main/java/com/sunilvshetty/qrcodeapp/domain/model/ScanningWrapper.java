package com.sunilvshetty.qrcodeapp.domain.model;

import android.app.Dialog;
import android.content.Context;

import com.sunilvshetty.qrcodeapp.QRCodeApp;
import com.sunilvshetty.qrcodeapp.data.local.HistoryDatabase;
import com.sunilvshetty.qrcodeapp.presentation.ui.ResultDisplayDialog;
import com.google.mlkit.vision.barcode.common.Barcode;

import java.util.Objects;

public class ScanningWrapper {

    private Dialog dialog;
    private final Code code;
    private boolean scanned;
    private DismissListener dismissListener;

    public ScanningWrapper(Code code) {
        this.code = code;
    }

    public ScanningWrapper(Barcode barcode, DismissListener dismissListener) {
        this.code = new Code(barcode);
        this.dismissListener = dismissListener;
    }

    public Code getCode() {
        return code;
    }

    public void release() {
        QRCodeApp.globalExService.submit(() -> {

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            scanned = false;

            dismissListener.destroy(this);
        });

    }

    public void display(Context ctx, boolean showDialog) {
        if (!scanned) {
            if (showDialog) {
                dialog = new ResultDisplayDialog(ctx, code);
                dialog.setOnDismissListener(__ -> release());
                dialog.show();
            }
            scanned = true;

            HistoryDatabase.insertCode(ctx, code);
        }
    }

    public void dismissDialog() {
        if (dialog != null) {
            dialog.dismiss();
        }
        dialog = null;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ScanningWrapper that = (ScanningWrapper) o;
        return code.equals(that.code);

    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }

    public interface DismissListener {
        void destroy(ScanningWrapper instance);
    }

}
