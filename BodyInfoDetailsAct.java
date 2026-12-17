package com.example.xrayscanner;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;

import java.util.ArrayList;

public class BodyInfoDetailsAct extends AppCompatActivity {
    RecyclerView recyclerView;
    TextView textView;
    ImageView back_btn;
    AdView mAdView;
    InterstitialAd mInterstitialAd;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_body_info_details);

        //Banner ADMOB
        MobileAds.initialize(this, new OnInitializationCompleteListener() {
            @Override
            public void onInitializationComplete(InitializationStatus initializationStatus) {
            }
        });
        mAdView = findViewById(R.id.adView);
        AdRequest adRequest = new AdRequest.Builder().build();
        mAdView.loadAd(adRequest);

        Interstitialad();

        recyclerView = findViewById(R.id.recycler_details);
        textView = findViewById(R.id.toolbar_text);
        back_btn = findViewById(R.id.details_back_btn);

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        String categories = getIntent().getStringExtra("cate");

        if (categories.equals("muscular")) {

            textView.setText("Muscular System");
            LinearLayoutManager gridLayoutManager = new LinearLayoutManager(this);
            recyclerView.setLayoutManager(gridLayoutManager);
            ArrayList<BodyInfoDetailsModel> list = new ArrayList<>();

            list.add(new BodyInfoDetailsModel("Human Muscles System", R.drawable.ic_muscular, "muscularr","overview"));
            list.add(new BodyInfoDetailsModel("Neck Muscles View", R.drawable.ic_muscular, "muscularr","applications"));
            list.add(new BodyInfoDetailsModel("Back Muscles View", R.drawable.ic_muscular, "muscularr","generation"));
            list.add(new BodyInfoDetailsModel("Shoulder Muscles View", R.drawable.ic_muscular, "muscularr","types"));
            list.add(new BodyInfoDetailsModel("Aram Muscles View", R.drawable.ic_muscular, "muscularr","components"));
            list.add(new BodyInfoDetailsModel("Wrist Muscles View", R.drawable.ic_muscular,"muscularr", "cpu"));
            list.add(new BodyInfoDetailsModel("Hand Muscles View", R.drawable.ic_muscular,"muscularr", "input"));
            list.add(new BodyInfoDetailsModel("Abdomen Muscles View", R.drawable.ic_muscular, "muscularr","output"));
            list.add(new BodyInfoDetailsModel("Hips & Legs Muscles View", R.drawable.ic_muscular, "muscularr","memory"));
            list.add(new BodyInfoDetailsModel("Muscles of Human Facial Expressions", R.drawable.ic_muscular,"muscularr", "ram"));

            BodyInfoDetailsAdapter adapter = new BodyInfoDetailsAdapter(this, list, new BodyInfoDetailsAdapter.ListClickListener() {
                @Override
                public void onClick(BodyInfoDetailsModel click_pos, int position) {

                    if (position % 3 == 1) {
                        if (mInterstitialAd != null) {
                            mInterstitialAd.show(BodyInfoDetailsAct.this);
                            mInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                                @Override
                                public void onAdDismissedFullScreenContent() {
                                    super.onAdDismissedFullScreenContent();

                                    Intent intent=new Intent(BodyInfoDetailsAct.this, BodyInfoDataAct.class);
                                    intent.putExtra("sub_cat",click_pos.getSub_cat());
                                    intent.putExtra("cat",click_pos.getCat());
                                    startActivity(intent);

                                    mInterstitialAd = null;
                                    Interstitialad();
                                }
                            });
                        } else
                        {
                            Intent intent=new Intent(BodyInfoDetailsAct.this, BodyInfoDataAct.class);
                            intent.putExtra("sub_cat",click_pos.getSub_cat());
                            intent.putExtra("cat",click_pos.getCat());
                            startActivity(intent);
                        }
                    }
                    else
                    {
                        Intent intent=new Intent(BodyInfoDetailsAct.this, BodyInfoDataAct.class);
                        intent.putExtra("sub_cat",click_pos.getSub_cat());
                        intent.putExtra("cat",click_pos.getCat());
                        startActivity(intent);
                    }
                }

            });
            recyclerView.setAdapter(adapter);
        }

        else if (categories.equals("skeletal")){

            textView.setText("Skeletal System");
            LinearLayoutManager gridLayoutManager = new LinearLayoutManager(this);
            recyclerView.setLayoutManager(gridLayoutManager);
            ArrayList<BodyInfoDetailsModel> list = new ArrayList<>();

            list.add(new BodyInfoDetailsModel("What is Skeletal System?", R.drawable.ic_skeletal, "skeletall","overview"));
            list.add(new BodyInfoDetailsModel("Axial and Visceral", R.drawable.ic_skeletal, "skeletall","applications"));
            list.add(new BodyInfoDetailsModel("Hyoid: Anchoring Function", R.drawable.ic_skeletal,"skeletall", "generation"));
            list.add(new BodyInfoDetailsModel("Facial Bones and Their Complex Functions", R.drawable.ic_skeletal,"skeletall", "types"));
            list.add(new BodyInfoDetailsModel("The Vertebral Column", R.drawable.ic_skeletal, "skeletall","components"));
            list.add(new BodyInfoDetailsModel("Rib Cage: Thoracic Basket", R.drawable.ic_skeletal, "skeletall","cpu"));
            list.add(new BodyInfoDetailsModel("The Appendicular Skeleton", R.drawable.ic_skeletal, "skeletall","input"));
            list.add(new BodyInfoDetailsModel("Bones of Arams and Legs: Hands and Feets", R.drawable.ic_skeletal, "skeletall","output"));
            list.add(new BodyInfoDetailsModel("Conditions and Disorders of Skeletal System", R.drawable.ic_skeletal, "skeletall","memory"));

            BodyInfoDetailsAdapter adapter = new BodyInfoDetailsAdapter(this, list, new BodyInfoDetailsAdapter.ListClickListener() {
                @Override
                public void onClick(BodyInfoDetailsModel click_pos, int position) {

                    if (position % 3 == 1) {
                        if (mInterstitialAd != null) {
                            mInterstitialAd.show(BodyInfoDetailsAct.this);
                            mInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                                @Override
                                public void onAdDismissedFullScreenContent() {
                                    super.onAdDismissedFullScreenContent();

                                    Intent intent=new Intent(BodyInfoDetailsAct.this, BodyInfoDataAct.class);
                                    intent.putExtra("sub_cat",click_pos.getSub_cat());
                                    intent.putExtra("cat",click_pos.getCat());
                                    startActivity(intent);

                                    mInterstitialAd = null;
                                    Interstitialad();
                                }
                            });
                        }
                        else
                        {
                            Intent intent=new Intent(BodyInfoDetailsAct.this, BodyInfoDataAct.class);
                            intent.putExtra("sub_cat",click_pos.getSub_cat());
                            intent.putExtra("cat",click_pos.getCat());
                            startActivity(intent);
                        }
                    }
                    else
                    {
                        Intent intent=new Intent(BodyInfoDetailsAct.this, BodyInfoDataAct.class);
                        intent.putExtra("sub_cat",click_pos.getSub_cat());
                        intent.putExtra("cat",click_pos.getCat());
                        startActivity(intent);
                    }

                }
            });

            recyclerView.setAdapter(adapter);
        }

        else if (categories.equals("nervous")){

            textView.setText("Nervous System");
            LinearLayoutManager gridLayoutManager = new LinearLayoutManager(this);
            recyclerView.setLayoutManager(gridLayoutManager);
            ArrayList<BodyInfoDetailsModel> list = new ArrayList<>();

            list.add(new BodyInfoDetailsModel("What is Nervous System?", R.drawable.ic_nervous, "nervouss","overview"));
            list.add(new BodyInfoDetailsModel("What does Nervous System Do?", R.drawable.ic_nervous, "nervouss","applications"));
            list.add(new BodyInfoDetailsModel("What are the parts of Nervous System?", R.drawable.ic_nervous,"nervouss", "generation"));
            list.add(new BodyInfoDetailsModel("What conditions and disorders effect the Nervous System?", R.drawable.ic_nervous,"nervouss", "types"));
            list.add(new BodyInfoDetailsModel("How do i keep my Nervous System healthy?", R.drawable.ic_nervous, "nervouss","components"));

            BodyInfoDetailsAdapter adapter = new BodyInfoDetailsAdapter(this, list, new BodyInfoDetailsAdapter.ListClickListener() {
                @Override
                public void onClick(BodyInfoDetailsModel click_pos, int position) {

                    if (position % 3 == 1) {
                        if (mInterstitialAd != null) {
                            mInterstitialAd.show(BodyInfoDetailsAct.this);
                            mInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                                @Override
                                public void onAdDismissedFullScreenContent() {
                                    super.onAdDismissedFullScreenContent();

                                    Intent intent=new Intent(BodyInfoDetailsAct.this, BodyInfoDataAct.class);
                                    intent.putExtra("sub_cat",click_pos.getSub_cat());
                                    intent.putExtra("cat",click_pos.getCat());
                                    startActivity(intent);

                                    mInterstitialAd = null;
                                    Interstitialad();
                                }
                            });
                        }
                        else
                        {
                            Intent intent=new Intent(BodyInfoDetailsAct.this, BodyInfoDataAct.class);
                            intent.putExtra("sub_cat",click_pos.getSub_cat());
                            intent.putExtra("cat",click_pos.getCat());
                            startActivity(intent);
                        }
                    }
                    else
                    {
                        Intent intent=new Intent(BodyInfoDetailsAct.this, BodyInfoDataAct.class);
                        intent.putExtra("sub_cat",click_pos.getSub_cat());
                        intent.putExtra("cat",click_pos.getCat());
                        startActivity(intent);
                    }

                }
            });
            recyclerView.setAdapter(adapter);
        }

        else if (categories.equals("respiratory")){

            textView.setText("Respiratory System");

            LinearLayoutManager gridLayoutManager = new LinearLayoutManager(this);
            recyclerView.setLayoutManager(gridLayoutManager);
            ArrayList<BodyInfoDetailsModel> list = new ArrayList<>();

            list.add(new BodyInfoDetailsModel("What is the Respiratory System?", R.drawable.ic_respiratory, "respiratoryy","overview"));
            list.add(new BodyInfoDetailsModel("What does the Respiratory System do?", R.drawable.ic_respiratory, "respiratoryy","applications"));
            list.add(new BodyInfoDetailsModel("What are the parts and their functions of Respiratory System?", R.drawable.ic_respiratory,"respiratoryy", "generation"));
            list.add(new BodyInfoDetailsModel("What condition affects the Respiratory System?", R.drawable.ic_respiratory, "respiratoryy","components"));
            list.add(new BodyInfoDetailsModel("How can I keep my Respiratory System healthy?", R.drawable.ic_respiratory, "respiratoryy","cpu"));
            list.add(new BodyInfoDetailsModel("When should I call a healthcare provider about an issue with my Respiratory System?", R.drawable.ic_respiratory, "respiratoryy","input"));

            BodyInfoDetailsAdapter adapter = new BodyInfoDetailsAdapter(this, list, new BodyInfoDetailsAdapter.ListClickListener() {
                @Override
                public void onClick(BodyInfoDetailsModel click_pos, int position) {

                    if (position % 3 == 1) {
                        if (mInterstitialAd != null) {
                            mInterstitialAd.show(BodyInfoDetailsAct.this);
                            mInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                                @Override
                                public void onAdDismissedFullScreenContent() {
                                    super.onAdDismissedFullScreenContent();

                                    Intent intent=new Intent(BodyInfoDetailsAct.this, BodyInfoDataAct.class);
                                    intent.putExtra("sub_cat",click_pos.getSub_cat());
                                    intent.putExtra("cat",click_pos.getCat());
                                    startActivity(intent);

                                    mInterstitialAd = null;
                                    Interstitialad();
                                }
                            });
                        }
                        else
                        {
                            Intent intent=new Intent(BodyInfoDetailsAct.this, BodyInfoDataAct.class);
                            intent.putExtra("sub_cat",click_pos.getSub_cat());
                            intent.putExtra("cat",click_pos.getCat());
                            startActivity(intent);
                        }
                    }
                    else
                    {
                        Intent intent=new Intent(BodyInfoDetailsAct.this, BodyInfoDataAct.class);
                        intent.putExtra("sub_cat",click_pos.getSub_cat());
                        intent.putExtra("cat",click_pos.getCat());
                        startActivity(intent);
                    }

                }
            });
            recyclerView.setAdapter(adapter);
        }

        else if (categories.equals("digestive")){

            textView.setText("Digestive System");
            LinearLayoutManager gridLayoutManager = new LinearLayoutManager(this);
            recyclerView.setLayoutManager(gridLayoutManager);
            ArrayList<BodyInfoDetailsModel> list = new ArrayList<>();

            list.add(new BodyInfoDetailsModel("What is Human Digestive System?", R.drawable.ic_digestive, "digestivee","overview"));
            list.add(new BodyInfoDetailsModel("Why is digestion important?", R.drawable.ic_digestive, "digestivee","applications"));
            list.add(new BodyInfoDetailsModel("Parts of the Human Digestive System", R.drawable.ic_digestive,"digestivee", "generation"));
            list.add(new BodyInfoDetailsModel("A full Digestion Process", R.drawable.ic_digestive,"digestivee", "types"));
            list.add(new BodyInfoDetailsModel("What are some common conditions that affect the digestive system?", R.drawable.ic_digestive, "digestivee","components"));
            list.add(new BodyInfoDetailsModel("How can I keep my digestive system healthy?", R.drawable.ic_digestive,"digestivee", "healthy"));
            list.add(new BodyInfoDetailsModel("How does my body control the digestive process?", R.drawable.ic_digestive, "digestivee","cpu"));
            list.add(new BodyInfoDetailsModel("When should I contact my healthcare provider about digestive system issues?", R.drawable.ic_digestive, "digestivee","input"));
            list.add(new BodyInfoDetailsModel("Frequently Asked Questions?", R.drawable.ic_digestive, "digestivee","output"));

            BodyInfoDetailsAdapter adapter = new BodyInfoDetailsAdapter(this, list, new BodyInfoDetailsAdapter.ListClickListener() {
                @Override
                public void onClick(BodyInfoDetailsModel click_pos, int position) {

                    if (position % 3 == 1) {
                        if (mInterstitialAd != null) {
                            mInterstitialAd.show(BodyInfoDetailsAct.this);
                            mInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                                @Override
                                public void onAdDismissedFullScreenContent() {
                                    super.onAdDismissedFullScreenContent();

                                    Intent intent=new Intent(BodyInfoDetailsAct.this, BodyInfoDataAct.class);
                                    intent.putExtra("sub_cat",click_pos.getSub_cat());
                                    intent.putExtra("cat",click_pos.getCat());
                                    startActivity(intent);

                                    mInterstitialAd = null;
                                    Interstitialad();
                                }
                            });
                        } else {
                            Intent intent=new Intent(BodyInfoDetailsAct.this, BodyInfoDataAct.class);
                            intent.putExtra("sub_cat",click_pos.getSub_cat());
                            intent.putExtra("cat",click_pos.getCat());
                            startActivity(intent);
                        }
                    } else {
                        Intent intent=new Intent(BodyInfoDetailsAct.this, BodyInfoDataAct.class);
                        intent.putExtra("sub_cat",click_pos.getSub_cat());
                        intent.putExtra("cat",click_pos.getCat());
                        startActivity(intent);
                    }

                }
            });
            recyclerView.setAdapter(adapter);
        }

        else if (categories.equals("vascular")){

            textView.setText("Vascular System");
            LinearLayoutManager gridLayoutManager = new LinearLayoutManager(this);
            recyclerView.setLayoutManager(gridLayoutManager);
            ArrayList<BodyInfoDetailsModel> list = new ArrayList<>();

            list.add(new BodyInfoDetailsModel("What is the Vascular System? ", R.drawable.ic_vascular, "vascularr","overview"));
            list.add(new BodyInfoDetailsModel("Functions of Circulatory System ", R.drawable.ic_vascular, "vascularr","applications"));
            list.add(new BodyInfoDetailsModel("Anatomy of Circulatory System ", R.drawable.ic_vascular,"vascularr", "generation"));
            list.add(new BodyInfoDetailsModel("Conditions and Disorders of Circulatory System ", R.drawable.ic_vascular,"vascularr", "types"));
            list.add(new BodyInfoDetailsModel("What is vascular disease? ", R.drawable.ic_vascular,"vascularr", "disease"));
            list.add(new BodyInfoDetailsModel("What are the effects of vascular disease?", R.drawable.ic_vascular,"vascularr", "effects"));
            list.add(new BodyInfoDetailsModel("Protect the health of your Circulatory System ", R.drawable.ic_vascular, "vascularr","components"));
            list.add(new BodyInfoDetailsModel("Frequently Asked Questions? ", R.drawable.ic_vascular,"vascularr", "questions"));

            BodyInfoDetailsAdapter adapter = new BodyInfoDetailsAdapter(this, list, new BodyInfoDetailsAdapter.ListClickListener() {
                @Override
                public void onClick(BodyInfoDetailsModel click_pos, int position) {

                    if (position % 3 == 1) {
                        if (mInterstitialAd != null) {
                            mInterstitialAd.show(BodyInfoDetailsAct.this);
                            mInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                                @Override
                                public void onAdDismissedFullScreenContent() {
                                    super.onAdDismissedFullScreenContent();

                                    Intent intent=new Intent(BodyInfoDetailsAct.this, BodyInfoDataAct.class);
                                    intent.putExtra("sub_cat",click_pos.getSub_cat());
                                    intent.putExtra("cat",click_pos.getCat());
                                    startActivity(intent);

                                    mInterstitialAd = null;
                                    Interstitialad();
                                }
                            });
                        } else {
                            Intent intent=new Intent(BodyInfoDetailsAct.this, BodyInfoDataAct.class);
                            intent.putExtra("sub_cat",click_pos.getSub_cat());
                            intent.putExtra("cat",click_pos.getCat());
                            startActivity(intent);
                        }
                    } else {
                        Intent intent=new Intent(BodyInfoDetailsAct.this, BodyInfoDataAct.class);
                        intent.putExtra("sub_cat",click_pos.getSub_cat());
                        intent.putExtra("cat",click_pos.getCat());
                        startActivity(intent);
                    }

                }
            });
            recyclerView.setAdapter(adapter);
        }


    }
        private void Interstitialad() {

            AdRequest adRequest = new AdRequest.Builder().build();

            InterstitialAd.load(this,getString(R.string.interstitial), adRequest,
                    new InterstitialAdLoadCallback() {
                        @Override
                        public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
                            // The mInterstitialAd reference will be null until
                            // an ad is loaded.
                            mInterstitialAd = interstitialAd;
                        }

                        @Override
                        public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                            // Handle the error
                            mInterstitialAd = null;

                        }
                    });

        }
}