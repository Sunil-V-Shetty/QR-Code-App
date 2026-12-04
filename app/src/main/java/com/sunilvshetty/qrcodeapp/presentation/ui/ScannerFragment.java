package com.sunilvshetty.qrcodeapp.presentation.ui;

import com.sunilvshetty.qrcodeapp.presentation.viewmodel.ScanViewModel;

import static android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.Preview;
import androidx.camera.core.UseCase;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.preference.PreferenceManager;

import com.sunilvshetty.qrcodeapp.R;
import com.sunilvshetty.qrcodeapp.core.callback.CameraFailureCallback;
import com.sunilvshetty.qrcodeapp.core.callback.CameraShutdownCallback;
import com.sunilvshetty.qrcodeapp.core.callback.Consumer;
import com.sunilvshetty.qrcodeapp.core.callback.SetTouchListenerCallback;
import com.sunilvshetty.qrcodeapp.core.callback.UseCaseCreator;
import com.sunilvshetty.qrcodeapp.databinding.FragmentScannerBinding;
import com.sunilvshetty.qrcodeapp.domain.exception.NoCameraException;
import com.sunilvshetty.qrcodeapp.domain.exception.ReferenceInvalidException;
import com.sunilvshetty.qrcodeapp.domain.model.Availability;
import com.sunilvshetty.qrcodeapp.domain.model.CameraAccess;
import com.sunilvshetty.qrcodeapp.domain.model.ScanningWrapper;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.google.mlkit.vision.barcode.BarcodeScanner;
import com.google.mlkit.vision.barcode.BarcodeScanning;
import com.google.mlkit.vision.common.InputImage;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ScannerFragment extends Fragment {
    private final String cameraPermission = Manifest.permission.CAMERA;
    private CameraAccess camAccessObj;
    private CameraShutdownCallback cameraShutdownCallback;
    private FragmentScannerBinding binding;
    private ExecutorService camExecutor;
    private final static String TAG = "ScannerFragment";
    private ScanViewModel vm;
    private final BarcodeScanner barcodeScanner = BarcodeScanning.getClient();

    private static final int CAMERA_REQUEST_CODE = 1000;
    private static final int GALLERY_REQUEST_CODE = 1001;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        super.onCreateView(inflater, container, savedInstanceState);
        binding = FragmentScannerBinding.inflate(getLayoutInflater());
        setHasOptionsMenu(true);

        UseCaseCreator useCaseCreator = () -> {

            Preview preview = new Preview.Builder().build();
            if (binding != null && binding.previewView != null) {
                preview.setSurfaceProvider(binding.previewView.getSurfaceProvider());
            }

            ImageAnalysis imageAnalysis = new ImageAnalysis.Builder()
                    .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                    .build();

            imageAnalysis.setAnalyzer(camExecutor, vm.getCodeAnalyzer());

            return new UseCase[]{preview, imageAnalysis};
        };

        try {
            camAccessObj = new CameraAccess(new WeakReference<>(getContext()), useCaseCreator);
        } catch (NoCameraException e) {
            noCamera();
        }
        return binding.getRoot();
    }

    @Override
    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater inflater) {
        super.onCreateOptionsMenu(menu, inflater);
        inflater.inflate(R.menu.menu_scan, menu);
    }

    @Override
    public void onPrepareOptionsMenu(@NonNull Menu menu) {
        super.onPrepareOptionsMenu(menu);
        if (camAccessObj.getFlash() == Availability.UNAVAILABLE) {
            menu.findItem(R.id.flash_toggle).setEnabled(false);
        }

    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == R.id.flash_toggle) {
            flashToggle();
        } else if (itemId == R.id.open_from_gallery) {
            analyzeFromGallery();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        Intent intent = requireActivity().getIntent();
        if (!(intent == null || intent.getType() == null || !intent.getType().startsWith("image/"))) {

            Uri uri = intent.getParcelableExtra(Intent.EXTRA_STREAM);
            processImageUri(uri);
            requireActivity().setIntent(null);
        }

        vm = new ViewModelProvider.AndroidViewModelFactory(requireActivity().getApplication()).create(ScanViewModel.class);

        camExecutor = Executors.newSingleThreadExecutor();

        vm.getCodes().observe(getViewLifecycleOwner(), scanningWrappers -> {
            for (ScanningWrapper s : scanningWrappers) {
                s.display(getContext(), !vm.getBatchScanEnabled());
            }
        });

        vm.getModelDownloaded().observe(getViewLifecycleOwner(), downloaded -> {
            if (downloaded == Boolean.FALSE) {

                Snackbar.make(view, R.string.no_model, Snackbar.LENGTH_LONG).show();
            }
        });

        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(requireContext());
        if (prefs.contains("batch_scan")) {
            vm.setBatchScanEnabled(prefs.getBoolean("batch_scan", false));
        }
        vm.getBatchScanEnabledLiveData().observe(getViewLifecycleOwner(), enabled -> {
            binding.floatingTooltip.floatingTooltipRoot.setClickable(enabled);
        });

        vm.getNumberOfCodesScannedLiveData().observe(getViewLifecycleOwner(), num -> {
            if (vm.getBatchScanEnabled()) {
                binding.floatingTooltip.batchScanProceed.setVisibility(num > 0 ? View.VISIBLE : View.GONE);

                String tooltipText = num > 0
                        ? getResources().getQuantityString(R.plurals.codes_scanned, num, num)
                        : getString(R.string.position_code);
                binding.floatingTooltip.floatingTooltipDescription.setText(tooltipText);
            }
        });
        binding.floatingTooltip.floatingTooltipRoot.setOnClickListener(v -> {

            if (vm.getBatchScanEnabled() && vm.getNumberOfCodesScanned() > 0) {

                NavController navController = Navigation.findNavController(view);
                navController.navigate(R.id.action_scannerFragment_to_historyFragment);
            }
        });

        com.sunilvshetty.qrcodeapp.data.preferences.Settings globalSettings = com.sunilvshetty.qrcodeapp.data.preferences.Settings.getInstance(getContext());

        if (!globalSettings.getShouldShowOnboarding()) {
            int permissionStatus = requireContext().checkSelfPermission(cameraPermission);
            if (permissionStatus == PackageManager.PERMISSION_GRANTED) {

                startCamera();

            } else if (shouldShowRequestPermissionRationale(cameraPermission)) {
                displayRationale();
            } else {
                requestPm();
            }
        }

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (vm.getCodes() == null) return;
        if (vm.getCodes().getValue() == null) return;

        for (ScanningWrapper s: vm.getCodes().getValue()) {
            s.dismissDialog();
        }
        binding = null;
        if (cameraShutdownCallback != null) {

            cameraShutdownCallback.shutdown();
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (camExecutor != null) {
            camExecutor.shutdown();
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == GALLERY_REQUEST_CODE && resultCode == Activity.RESULT_OK && data != null) {
            Uri selectedImg = data.getData();
            processImageUri(selectedImg);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        if (requestCode == CAMERA_REQUEST_CODE) {
            if (permissions.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                startCamera();
            } else if (shouldShowRequestPermissionRationale(cameraPermission)) {
                displayRationale();
            } else if (requireContext().checkSelfPermission(cameraPermission) == PackageManager.PERMISSION_DENIED
                    && !shouldShowRequestPermissionRationale(cameraPermission)) {
                permissionDeniedPermanently();
            }
        }
    }

    private void processImageUri(Uri selectedImg) {
        if (selectedImg == null) {
            imageNotFound(getContext());
            return;
        }

        InputStream inputStream = openInputStream(selectedImg);
        if (inputStream == null) return;

        Bitmap bmp = BitmapFactory.decodeStream(inputStream);

        processImage(inputStream, bmp, detected -> {
            if (!detected) {
                Snackbar.make(requireView(), R.string.no_codes_detected, Snackbar.LENGTH_SHORT).show();
            }
        });
    }

    private void processImage(InputStream inputStream, Bitmap bmp, Consumer<Boolean> detected) {

        InputImage inputImage = InputImage.fromBitmap(bmp, 0);
        barcodeScanner.process(inputImage)
                .addOnSuccessListener(barcodes -> {
                    vm.scanBarcodes(barcodes);
                    detected.accept(barcodes.size() > 0);
                })
                .addOnCompleteListener(task -> {
                    try {
                        inputStream.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                });
    }

    private InputStream openInputStream(Uri selectedImg) {
        ContentResolver cr = requireActivity().getContentResolver();
        InputStream inputStream;
        try {
            inputStream = cr.openInputStream(selectedImg);
            if (inputStream == null) {
                imageNotFound(getContext());
                return null;
            }
        } catch (FileNotFoundException e) {
            imageNotFound(getContext());
            return null;
        }
        return inputStream;
    }

    private void imageNotFound(Context context) {
        Toast.makeText(context, R.string.img_not_found, Toast.LENGTH_SHORT).show();
    }

    private void flashToggle() {
        if (camAccessObj.getFlash() == Availability.ON) {
            camAccessObj.toggleFlash(Availability.OFF);

        } else {
            camAccessObj.toggleFlash(Availability.ON);

        }
    }

    public void analyzeFromGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK, EXTERNAL_CONTENT_URI);
        intent.putExtra(Intent.EXTRA_MIME_TYPES, "image/*");
        startActivityForResult(intent, GALLERY_REQUEST_CODE);
    }

    private void requestPm() {

        requestPermissions(new String[]{cameraPermission}, CAMERA_REQUEST_CODE);
    }

    private void displayRationale() {

        new MaterialAlertDialogBuilder(requireContext())
                .setTitle(R.string.cam_pm)
                .setMessage(R.string.grant_pm_rationale)
                .setPositiveButton(R.string.grant, (dialog, which) -> requestPm())
                .setNegativeButton(R.string.cancel, (dialog, which) -> permissionDenied())
                .setCancelable(false)
                .create()
                .show();
    }

    private void permissionDenied() {

        Snackbar snack = Snackbar.make(binding.coordinatorLayout,
                R.string.pm_denial, Snackbar.LENGTH_INDEFINITE)
                .setAction(R.string.grant, v -> requestPm());

        setMargins(snack);
        snack.setBehavior(new DisableSwipeBehavior());

        snack.show();
    }

    private void permissionDeniedPermanently() {
        Snackbar snack = Snackbar.make(binding.previewView, R.string.pm_denial_permanant, Snackbar.LENGTH_INDEFINITE);
        snack.setAction(R.string.grant, v -> {
            Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
            Uri pkg = Uri.fromParts("package", requireContext().getPackageName(), null);
            intent.setData(pkg);
            startActivity(intent);
        });
        setMargins(snack);
        snack.show();
    }

    private void setMargins(Snackbar snack) {
        CoordinatorLayout.LayoutParams params = ((CoordinatorLayout.LayoutParams) snack.getView().getLayoutParams());
        if (requireActivity().findViewById(R.id.bottomNav) != null) {
            params.bottomMargin = requireActivity().findViewById(R.id.bottomNav).getHeight();
        }
        snack.getView().setLayoutParams(params);
    }

    @SuppressLint("ClickableViewAccessibility")
    public void startCamera() {
        CameraFailureCallback cameraFailureCallback = cameraFailureDialog();

        SetTouchListenerCallback touchListenerCallback = listener -> binding.previewView.setOnTouchListener(listener);

        try {
            cameraShutdownCallback = camAccessObj.startCamera(getViewLifecycleOwner(), cameraFailureCallback, touchListenerCallback);

        } catch (ReferenceInvalidException e) {
            Log.e(TAG, "Context invalid.");
        }

    }

    @NonNull
    private CameraFailureCallback cameraFailureDialog() {
        return e -> Log.e(TAG, "Camera unavailable.");
    }

    private void noCamera() {
        AlertDialog cameraWarningDialog = new MaterialAlertDialogBuilder(requireContext())
                .setTitle(R.string.no_cam)
                .setMessage(R.string.no_cam_msg)
                .create();

        cameraWarningDialog.show();
    }

    private static class DisableSwipeBehavior extends BaseTransientBottomBar.Behavior {
        @Override
        public boolean canSwipeDismissView(@NonNull View view) {
            return false;
        }
    }

}
