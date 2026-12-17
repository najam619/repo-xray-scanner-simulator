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

public class BodyInfoAct extends AppCompatActivity {
    RecyclerView recyclerView;
    AdView mAdView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_body_info);

        //Banner ADMOB
        MobileAds.initialize(this, new OnInitializationCompleteListener() {
            @Override
            public void onInitializationComplete(InitializationStatus initializationStatus) {

            }
        });

        mAdView = findViewById(R.id.adViewInfo);
        AdRequest adRequest = new AdRequest.Builder().build();
        mAdView.loadAd(adRequest);

        recyclerView=findViewById(R.id.recycler_view);

        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
        recyclerView.setLayoutManager(gridLayoutManager);

        ArrayList<BodyInfoModel> list = new ArrayList<>();

        list.add(new BodyInfoModel(R.drawable.ic_muscular,"Muscular \n System","muscular"));
        list.add(new BodyInfoModel(R.drawable.ic_skeletal,"Skeletal \n System","skeletal"));
        list.add(new BodyInfoModel(R.drawable.ic_nervous,"Nervous \n System","nervous"));
        list.add(new BodyInfoModel(R.drawable.ic_respiratory,"Respiratory \n System","respiratory"));
        list.add(new BodyInfoModel(R.drawable.ic_digestive,"Digestive \n System","digestive"));
        list.add(new BodyInfoModel(R.drawable.ic_vascular,"Vascular \n System","vascular"));

        BodyInfoAdapter mainAdapter = new BodyInfoAdapter(list, this);
        recyclerView.setAdapter(mainAdapter);

    }

}