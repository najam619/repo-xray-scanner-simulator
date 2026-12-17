package com.example.xrayscanner;

import android.app.Activity;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;

import java.util.ArrayList;

public class BodyScanAdapter extends RecyclerView.Adapter<BodyScanAdapter.MainHolder> {

    ArrayList<BodyInfoModel> list;
    Activity context; 
    InterstitialAd mInterstitialAd;

    public BodyScanAdapter(ArrayList<BodyInfoModel> list, Activity context) {
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public BodyScanAdapter.MainHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.sample_main,parent,false);
        return new BodyScanAdapter.MainHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BodyScanAdapter.MainHolder holder, int position) {
        BodyInfoModel model=list.get(position);
        holder.imageView.setImageResource(model.getPic());
        holder.textView.setText(model.getText());

        Interstitialad();

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int pos=holder.getAdapterPosition();

                if (pos % 2 == 1) {
                    if (mInterstitialAd != null) {
                        mInterstitialAd.show(context);
                        mInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                            @Override
                            public void onAdDismissedFullScreenContent() {
                                super.onAdDismissedFullScreenContent();

                                Intent intent=new Intent(context, BodyScannerAct.class);
                                intent.putExtra("img","lists");
                                intent.putExtra("cate",model.getCategories());
                                context.startActivity(intent);

                                mInterstitialAd = null;
                                Interstitialad();
                            }
                        });
                    }
                    else
                    {
                        Intent intent=new Intent(context, BodyScannerAct.class);
                        intent.putExtra("img","lists");
                        intent.putExtra("cate",model.getCategories());
                        context.startActivity(intent);
                    }
                }
                else
                {
                    Intent intent=new Intent(context, BodyScannerAct.class);
                    intent.putExtra("img","lists");
                    intent.putExtra("cate",model.getCategories());
                    context.startActivity(intent);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class MainHolder extends RecyclerView.ViewHolder {

        TextView textView;
        ImageView imageView;
        CardView cardView;
        public MainHolder(@NonNull View itemView) {
            super(itemView);
            imageView=itemView.findViewById(R.id.img_view_main_adapter);
            textView=itemView.findViewById(R.id.maintxtview);
            cardView=itemView.findViewById(R.id.main_card_view);
        }
    }

    private void Interstitialad() {

        AdRequest adRequest = new AdRequest.Builder().build();

        InterstitialAd.load(context, context.getString(R.string.interstitial), adRequest,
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

