package com.example.xrayscanner;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.ads.nativead.NativeAdView;

import java.util.Objects;

public class BodyInfoDataAct extends AppCompatActivity {

    ImageView back_arrow;
    WebView webView;
    TextView textView;
    AdView mAdView;
    NativeAd nativeAd;
    ShimmerFrameLayout NativeShimmer;
    RelativeLayout Laynative;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_body_info_data);
        //Banner ADMOB
        MobileAds.initialize(this, new OnInitializationCompleteListener() {
            @Override
            public void onInitializationComplete(InitializationStatus initializationStatus) {
            }
        });

        mAdView = findViewById(R.id.adView);
        AdRequest adRequest = new AdRequest.Builder().build();
        mAdView.loadAd(adRequest);

        nativead();

        Laynative = findViewById(R.id.Laynative);
        NativeShimmer = findViewById(R.id.shimmer_container_Native);

        ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo netInfo = cm.getActiveNetworkInfo();
        if (netInfo != null && netInfo.isConnectedOrConnecting()) {

            NativeShimmer.setVisibility(View.VISIBLE);
            NativeShimmer.startShimmer();

        } else
        {
            NativeShimmer.setVisibility(View.GONE);
            NativeShimmer.stopShimmer();
        }

        back_arrow = findViewById(R.id.back_btn);
        webView = findViewById(R.id.webView);
        textView = findViewById(R.id.toolbar_text);

        back_arrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        Intent intent = getIntent();

        if (Objects.equals(intent.getStringExtra("cat"), "muscularr")) {

            textView.setText("Muscular System");


            if (Objects.equals(intent.getStringExtra("sub_cat"), "overview")) {
                webView.loadUrl("file:///android_asset/muscular1.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "applications")) {
                webView.loadUrl("file:///android_asset/muscular2.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "generation")) {
                webView.loadUrl("file:///android_asset/muscular3.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "types")) {
                webView.loadUrl("file:///android_asset/muscular4.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "components")) {
                webView.loadUrl("file:///android_asset/muscular5.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "cpu")) {
                webView.loadUrl("file:///android_asset/muscular6.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "input")) {
                webView.loadUrl("file:///android_asset/muscular7.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "output")) {
                webView.loadUrl("file:///android_asset/muscular8.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "memory")) {
                webView.loadUrl("file:///android_asset/muscular9.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "ram")) {
                webView.loadUrl("file:///android_asset/muscular10.html");
            }

        }

        else if (Objects.equals(intent.getStringExtra("cat"), "skeletall")) {

            textView.setText("Skeletal System");

            if (Objects.equals(intent.getStringExtra("sub_cat"), "overview")) {
                webView.loadUrl("file:///android_asset/skeletal1.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "applications")) {
                webView.loadUrl("file:///android_asset/skeletal2.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "generation")) {
                webView.loadUrl("file:///android_asset/skeletal3.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "types")) {
                webView.loadUrl("file:///android_asset/skeletal4.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "components")) {
                webView.loadUrl("file:///android_asset/skeletal5.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "cpu")) {
                webView.loadUrl("file:///android_asset/skeletal6.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "input")) {
                webView.loadUrl("file:///android_asset/skeletal7.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "output")) {
                webView.loadUrl("file:///android_asset/skeletal8.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "memory")) {
                webView.loadUrl("file:///android_asset/skeletal9.html");
            }


        }

        else if (Objects.equals(intent.getStringExtra("cat"), "nervouss")) {

            textView.setText("Nervous System");


            if (Objects.equals(intent.getStringExtra("sub_cat"), "overview")) {
                webView.loadUrl("file:///android_asset/nervous1.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "applications")) {
                webView.loadUrl("file:///android_asset/nervous2.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "generation")) {
                webView.loadUrl("file:///android_asset/nervous3.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "types")) {
                webView.loadUrl("file:///android_asset/nervous4.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "components")) {
                webView.loadUrl("file:///android_asset/nervous5.html");
            }

        }

        else if (Objects.equals(intent.getStringExtra("cat"), "respiratoryy")) {

            textView.setText("Respiratory System");

            if (Objects.equals(intent.getStringExtra("sub_cat"), "overview")) {
                webView.loadUrl("file:///android_asset/respiratory1.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "applications")) {
                webView.loadUrl("file:///android_asset/respiratory2.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "generation")) {
                webView.loadUrl("file:///android_asset/respiratory3.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "components")) {
                webView.loadUrl("file:///android_asset/respiratory4.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "cpu")) {
                webView.loadUrl("file:///android_asset/respiratory5.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "input")) {
                webView.loadUrl("file:///android_asset/respiratory6.html");
            }


        }

        else if (Objects.equals(intent.getStringExtra("cat"), "digestivee")) {

            textView.setText("Digestive System");

            if (Objects.equals(intent.getStringExtra("sub_cat"), "overview")) {
                webView.loadUrl("file:///android_asset/digestive1.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "applications")) {
                webView.loadUrl("file:///android_asset/digestive2.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "generation")) {
                webView.loadUrl("file:///android_asset/digestive3.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "types")) {
                webView.loadUrl("file:///android_asset/digestive4.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "components")) {
                webView.loadUrl("file:///android_asset/digestive5.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "healthy")) {
                webView.loadUrl("file:///android_asset/digestive6.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "cpu")) {
                webView.loadUrl("file:///android_asset/digestive7.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "input")) {
                webView.loadUrl("file:///android_asset/digestive8.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "output")) {
                webView.loadUrl("file:///android_asset/digestive9.html");
            }

        }

        else if (Objects.equals(intent.getStringExtra("cat"), "vascularr")) {

            textView.setText("Vascular System");

            if (Objects.equals(intent.getStringExtra("sub_cat"), "overview")) {
                webView.loadUrl("file:///android_asset/vascular1.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "applications")) {
                webView.loadUrl("file:///android_asset/vascular2.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "generation")) {
                webView.loadUrl("file:///android_asset/vascular3.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "types")) {
                webView.loadUrl("file:///android_asset/vascular4.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "disease")) {
                webView.loadUrl("file:///android_asset/vascular6.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "effects")) {
                webView.loadUrl("file:///android_asset/vascular7.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "components")) {
                webView.loadUrl("file:///android_asset/vascular5.html");
            }
            else if (Objects.equals(intent.getStringExtra("sub_cat"), "questions")) {
                webView.loadUrl("file:///android_asset/vascular8.html");
            }

        }

    }

    public  void populateNativeAdView(NativeAd nativeAd, NativeAdView adView) {
        // Set the media view. Media content will be automatically populated in the media view once
        // adView.setNativeAd() is called.
        MediaView mediaView = adView.findViewById(R.id.ad_media);
        adView.setMediaView(mediaView);
        // Set other ad assets.
        adView.setHeadlineView(adView.findViewById(R.id.ad_headline));
        adView.setBodyView(adView.findViewById(R.id.ad_body));
        adView.setCallToActionView(adView.findViewById(R.id.ad_call_to_action));
        adView.setIconView(adView.findViewById(R.id.ad_app_icon));
        adView.setPriceView(adView.findViewById(R.id.ad_price));
        adView.setStarRatingView(adView.findViewById(R.id.ad_stars));
        adView.setStoreView(adView.findViewById(R.id.ad_store));
        adView.setAdvertiserView(adView.findViewById(R.id.ad_advertiser));

        // The headline is guaranteed to be in every NativeAd.
        ((TextView) adView.getHeadlineView()).setText(nativeAd.getHeadline());

        // These assets aren't guaranteed to be in every NativeAd, so it's important to
        // check before trying to display them.
        if (nativeAd.getBody() == null) {
            adView.getBodyView().setVisibility(View.INVISIBLE);
        } else
        {
            adView.getBodyView().setVisibility(View.VISIBLE);
            ((TextView) adView.getBodyView()).setText(nativeAd.getBody());
        }

        if (nativeAd.getCallToAction() == null) {
            adView.getCallToActionView().setVisibility(View.INVISIBLE);
        } else
        {
            adView.getCallToActionView().setVisibility(View.VISIBLE);
            ((Button) adView.getCallToActionView()).setText(nativeAd.getCallToAction());
        }

        if (nativeAd.getIcon() == null) {
            adView.getIconView().setVisibility(View.GONE);
        } else
        {
            ((ImageView) adView.getIconView()).setImageDrawable(
                    nativeAd.getIcon().getDrawable());
            adView.getIconView().setVisibility(View.VISIBLE);
        }

        if (nativeAd.getPrice() == null) {
            adView.getPriceView().setVisibility(View.INVISIBLE);
        } else
        {
            adView.getPriceView().setVisibility(View.VISIBLE);
            ((TextView) adView.getPriceView()).setText(nativeAd.getPrice());
        }

        if (nativeAd.getStore() == null) {
            adView.getStoreView().setVisibility(View.INVISIBLE);
        } else
        {
            adView.getStoreView().setVisibility(View.VISIBLE);
            ((TextView) adView.getStoreView()).setText(nativeAd.getStore());
        }

        if (nativeAd.getStarRating() == null || nativeAd.getStarRating() < 3) {
            adView.getStarRatingView().setVisibility(View.INVISIBLE);
        } else
        {
            ((RatingBar) adView.getStarRatingView())
                    .setRating(nativeAd.getStarRating().floatValue());
            adView.getStarRatingView().setVisibility(View.VISIBLE);
        }

        if (nativeAd.getAdvertiser() == null) {
            adView.getAdvertiserView().setVisibility(View.INVISIBLE);
        } else
        {
            ((TextView) adView.getAdvertiserView()).setText(nativeAd.getAdvertiser());
            adView.getAdvertiserView().setVisibility(View.VISIBLE);
        }

        adView.setNativeAd(nativeAd);

    }

    private void nativead() {
        AdLoader.Builder builder = new AdLoader.Builder(this, getString(R.string.native_id));
        builder.forNativeAd(new NativeAd.OnNativeAdLoadedListener() {
            @Override
            public void onNativeAdLoaded(NativeAd unifiedNativeAd) {

                if (nativeAd != null) {
                    nativeAd.destroy();
                }
                nativeAd = unifiedNativeAd;
                FrameLayout frameLayout = findViewById(R.id.fl_adplaceholderMain);
                @SuppressLint("InflateParams") NativeAdView adView = (NativeAdView) getLayoutInflater().inflate(R.layout.mediation_native_ad, null);

                populateNativeAdView(unifiedNativeAd, adView);
                frameLayout.removeAllViews();
                frameLayout.addView(adView);

                NativeShimmer.setVisibility(View.GONE);
                NativeShimmer.stopShimmer();

                frameLayout.setVisibility(View.VISIBLE);
            }
        }).build();
        NativeAdOptions adOptions = new NativeAdOptions.Builder().build();
        builder.withNativeAdOptions(adOptions);
        AdLoader adLoader = builder.withAdListener(new AdListener() {
            public void onAdFailedToLoad(int i) {

            }
        }).build();
        adLoader.loadAd(new AdRequest.Builder().build());

    }
}