package com.sunilvshetty.qrcodeapp.presentation.ui;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;

import com.sunilvshetty.qrcodeapp.R;
import com.sunilvshetty.qrcodeapp.data.preferences.Settings;
import com.heinrichreimersoftware.materialintro.app.IntroActivity;
import com.heinrichreimersoftware.materialintro.slide.SimpleSlide;

public class OnboardingActivity extends IntroActivity {

    @Override
    public void onCreate(@Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        addSlide(
                new SimpleSlide.Builder()
                        .layout(com.heinrichreimersoftware.materialintro.R.layout.mi_fragment_simple_slide_scrollable)
                        .title(R.string.onboarding_welcome)
                        .description(R.string.onboarding_welcome_summary)
                        .background(R.color.onboarding_background)
                        .backgroundDark(R.color.onboarding_background_dark)
                        .build()
        );

        addSlide(
                new SimpleSlide.Builder()
                        .layout(com.heinrichreimersoftware.materialintro.R.layout.mi_fragment_simple_slide_scrollable)
                        .title(R.string.scan)
                        .description(R.string.onboarding_scan_summary)
                        .image(R.mipmap.onboarding_scan)
                        .background(R.color.onboarding_background)
                        .backgroundDark(R.color.onboarding_background_dark)
                        .build()
        );

        addSlide(
                new SimpleSlide.Builder()
                        .layout(com.heinrichreimersoftware.materialintro.R.layout.mi_fragment_simple_slide_scrollable)
                        .title(R.string.history)
                        .description(R.string.onboarding_history_summary)
                        .image(R.mipmap.onboarding_history)
                        .background(R.color.onboarding_background)
                        .backgroundDark(R.color.onboarding_background_dark)
                        .build()
        );

        addSlide(
                new SimpleSlide.Builder()
                        .layout(com.heinrichreimersoftware.materialintro.R.layout.mi_fragment_simple_slide_scrollable)
                        .title(R.string.create)
                        .description(R.string.onboarding_create_summary)
                        .image(R.mipmap.onboarding_create)
                        .background(R.color.onboarding_background)
                        .backgroundDark(R.color.onboarding_background_dark)
                        .build()

        );

        addSlide(
                new SimpleSlide.Builder()
                        .layout(com.heinrichreimersoftware.materialintro.R.layout.mi_fragment_simple_slide_scrollable)
                        .title(R.string.batch_scan)
                        .description(R.string.onboarding_batch_summary)
                        .image(R.mipmap.onboarding_batch)
                        .background(R.color.onboarding_background)
                        .backgroundDark(R.color.onboarding_background_dark)
                        .build()
        );

        addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                if (position == (getSlides().size() - 1)) {

                    Settings.getInstance(OnboardingActivity.this)
                            .setShouldShowOnboarding(false);
                }
            }

            @Override
            public void onPageSelected(int position) {

            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });

    }
}
