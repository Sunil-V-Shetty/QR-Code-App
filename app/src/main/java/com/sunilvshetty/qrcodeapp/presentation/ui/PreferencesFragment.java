package com.sunilvshetty.qrcodeapp.presentation.ui;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;

import com.sunilvshetty.qrcodeapp.R;
import com.sunilvshetty.qrcodeapp.AppUtils;
import com.sunilvshetty.qrcodeapp.core.callback.ManualResetPreferenceClickListener;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class PreferencesFragment extends PreferenceFragmentCompat {

    @Override
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        setPreferencesFromResource(R.xml.root_preferences, rootKey);
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable @org.jetbrains.annotations.Nullable ViewGroup container, @Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {

        View v = super.onCreateView(inflater, container, savedInstanceState);

        Preference sourceLink = findPreference("open_source");
        if (sourceLink != null) {
            sourceLink.setOnPreferenceClickListener(preference -> {
                Intent urlIntent = new Intent(Intent.ACTION_VIEW);
                Uri url = Uri.parse(getString(R.string.oss_link));
                urlIntent.setData(url);
                boolean appAvailable = AppUtils.launchIntentCheckAvailable(urlIntent, requireContext());
                if (!appAvailable) {
                    Toast.makeText(getContext(), R.string.no_browsers, Toast.LENGTH_SHORT).show();
                }
                return true;
            });
        }

        Preference aboutPreference = findPreference("about");
        if (aboutPreference != null) {
            setupAboutDialog(aboutPreference);
        }

        if (findPreference("share_app") != null) {
            findPreference("share_app").setOnPreferenceClickListener(preference -> {

                Intent sendIntent = new Intent();
                sendIntent.setAction(Intent.ACTION_SEND);
                sendIntent.putExtra(Intent.EXTRA_TEXT, getString(R.string.promo_share_description, getString(R.string.store_url)));
                sendIntent.setType("text/plain");

                startActivity(sendIntent);

                return true;
            });
        }

        return v;
    }

    private void setupAboutDialog(Preference preferenceToBeClicked) {

        WebView webView = new WebView(requireContext());
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return shouldOverrideUrlLoading(Uri.parse(url));
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri url = request.getUrl();
                return shouldOverrideUrlLoading(url);
            }

            private boolean shouldOverrideUrlLoading(Uri url) {
                AppUtils.launchWebPageExternally(getContext(), url);
                return true;
            }
        });
        webView.zoomBy(0.5F);

        MaterialAlertDialogBuilder ossDialog = new MaterialAlertDialogBuilder(requireContext());
        ossDialog.setView(webView);
        AlertDialog finalDialog = ossDialog.create();

        preferenceToBeClicked.setOnPreferenceClickListener(preference -> {
            webView.loadUrl("file:///android_asset/about.html");
            finalDialog.show();
            return true;
        });
    }
}
