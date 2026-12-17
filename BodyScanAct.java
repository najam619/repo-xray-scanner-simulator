package com.example.xrayscanner;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;

import java.util.ArrayList;

public class BodyScanAct extends AppCompatActivity {

    RecyclerView recyclerView;
    AdView mAdView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_body_scan);

        //Banner ADMOB
        MobileAds.initialize(this, new OnInitializationCompleteListener() {
            @Override
            public void onInitializationComplete(InitializationStatus initializationStatus) {

            }
        });

        mAdView = findViewById(R.id.adViewScan);
        AdRequest adRequest = new AdRequest.Builder().build();
        mAdView.loadAd(adRequest);

        recyclerView=findViewById(R.id.recycler_vieww);

        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
        recyclerView.setLayoutManager(gridLayoutManager);

        ArrayList<BodyInfoModel> list = new ArrayList<>();

        list.add(new BodyInfoModel(R.drawable.ic_head,"Head \n Body Scan","head"));
        list.add(new BodyInfoModel(R.drawable.ic_chest,"Chest \n Body Scan","chest"));
        list.add(new BodyInfoModel(R.drawable.ic_hand,"Hands \n Body Scan","hands"));
        list.add(new BodyInfoModel(R.drawable.ic_waist,"Waist \n Body Scan","waist"));
        list.add(new BodyInfoModel(R.drawable.ic_legs,"Legs \n Body Scan","legs"));
        list.add(new BodyInfoModel(R.drawable.ic_foot,"Foots \n Body Scan","foots"));

        BodyScanAdapter mainAdapter = new BodyScanAdapter(list, this);
        recyclerView.setAdapter(mainAdapter);

    }
}