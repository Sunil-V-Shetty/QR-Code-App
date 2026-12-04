package com.sunilvshetty.qrcodeapp.domain.model;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.view.ScaleGestureDetector;

import androidx.camera.core.Camera;
import androidx.camera.core.CameraControl;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.UseCase;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;

import com.sunilvshetty.qrcodeapp.AppUtils;
import com.sunilvshetty.qrcodeapp.core.callback.CameraFailureCallback;
import com.sunilvshetty.qrcodeapp.core.callback.CameraShutdownCallback;
import com.sunilvshetty.qrcodeapp.core.callback.SetTouchListenerCallback;
import com.sunilvshetty.qrcodeapp.core.callback.UseCaseCreator;
import com.sunilvshetty.qrcodeapp.domain.exception.NoCameraException;
import com.sunilvshetty.qrcodeapp.domain.exception.ReferenceInvalidException;
import com.google.common.util.concurrent.ListenableFuture;

import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;

public class CameraAccess {
    private @Availability int mFlash;
    private final WeakReference<Context> wctx;
    private final boolean mHasCamera;
    private final UseCaseCreator mUseCaseCreator;
    private CameraControl cameraControl;

    public CameraAccess(final WeakReference<Context> wctx, final UseCaseCreator useCaseCreator) throws NoCameraException {

        this.wctx = wctx;
        assert wctx.get() != null;

        if (!wctx.get().getPackageManager().hasSystemFeature(PackageManager.FEATURE_CAMERA_ANY)){
            mHasCamera = false;
            throw new NoCameraException("No camera available");
        } else {
            mHasCamera = true;
        }

        if (wctx.get().getPackageManager().hasSystemFeature(PackageManager.FEATURE_CAMERA_FLASH)){
            mFlash = Availability.OFF;
        } else {
            mFlash = Availability.UNAVAILABLE;
        }

        mUseCaseCreator = useCaseCreator;

    }

    public CameraShutdownCallback startCamera(LifecycleOwner lifecycleOwner, CameraFailureCallback cameraFailureCallback, SetTouchListenerCallback setTouchListenerCallback) throws ReferenceInvalidException {
        if (wctx.get() == null) {
            throw new ReferenceInvalidException("Weak reference to context is null.");
        }
        final ListenableFuture<ProcessCameraProvider> cpf = ProcessCameraProvider.getInstance(wctx.get().getApplicationContext());

        cpf.addListener(() -> {

            ProcessCameraProvider cp;
            try {
                cp = cpf.get();
            } catch (InterruptedException | ExecutionException e) {
                e.printStackTrace();
                cp = null;
            }

            UseCase[] useCases = mUseCaseCreator.create();
            CameraSelector cs = CameraSelector.DEFAULT_BACK_CAMERA;

            try {
                if (cp == null) {
                    throw new NullPointerException("Camera Provider Unavailable");
                }

                cp.unbindAll();
                Camera camera = cp.bindToLifecycle(lifecycleOwner, cs, useCases[0], useCases[1]);
                cameraControl = camera.getCameraControl();

                ScaleGestureDetector.SimpleOnScaleGestureListener listener = new ScaleGestureDetector.SimpleOnScaleGestureListener() {
                    @Override
                    public boolean onScale(ScaleGestureDetector detector) {
                        float currentZoomRatio;

                        if (camera.getCameraInfo().getZoomState().getValue() != null) {
                            currentZoomRatio = camera.getCameraInfo().getZoomState().getValue().getZoomRatio();
                        } else {
                            currentZoomRatio = 0F;
                        }

                        float delta = detector.getScaleFactor();

                        cameraControl.setZoomRatio(currentZoomRatio * delta);

                        return true;
                    }
                };

                ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(wctx.get().getApplicationContext(), listener);

                setTouchListenerCallback.setTouchListener((view, motionEvent) -> {
                    boolean handled = scaleGestureDetector.onTouchEvent(motionEvent);
                    if (motionEvent.getActionMasked() == android.view.MotionEvent.ACTION_UP
                            && !scaleGestureDetector.isInProgress()) {
                        view.performClick();
                    }
                    return handled || motionEvent.getPointerCount() > 1;
                });

            } catch (Exception e) {
                cameraFailureCallback.run(e);
                e.printStackTrace();
            }

        }, ContextCompat.getMainExecutor(wctx.get()));

        @SuppressLint("RestrictedApi") CameraShutdownCallback shutdownCallback = () -> {
            ProcessCameraProvider pcp;
            try {
                pcp = cpf.get();
            } catch (ExecutionException | InterruptedException e) {
                e.printStackTrace();
                return;
            }
            pcp.unbindAll();

        };

        return shutdownCallback;

    }

    public void toggleFlash(@Availability int state) {
        if (state == Availability.UNAVAILABLE) {
            throw new RuntimeException("This must be an error in the code. Please do not set flash state to unavailable. Contact the app developers immediately if you see this message.");
        } else {
            if (cameraControl != null) {
                mFlash = state;
                cameraControl.enableTorch(AppUtils.availabilityToBoolean(state));
            }
        }
    }
    public @Availability int getFlash() {
        return mFlash;
    }

    public boolean hasCamera() {
        return mHasCamera;
    }
}
