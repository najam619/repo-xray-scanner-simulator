package com.example.xrayscanner;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class BodyInfoDetailsAdapter extends RecyclerView.Adapter<BodyInfoDetailsAdapter.DetailsHolder> {

    Context context;
    ArrayList<BodyInfoDetailsModel> list;
    private final ListClickListener mListClickListener;

    public BodyInfoDetailsAdapter(Context context, ArrayList<BodyInfoDetailsModel> list, BodyInfoDetailsAdapter.ListClickListener listClickListener) {
        this.context = context;
        this.list = list;
        this.mListClickListener = listClickListener;
    }

    @NonNull
    @Override
    public DetailsHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.sample_details,parent,false);
        return new DetailsHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DetailsHolder holder, int position) {

        BodyInfoDetailsModel model=list.get(position);
        holder.textView.setText(model.getTitle());
        holder.imageView.setImageResource(model.getImage());

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                mListClickListener.onClick(model,holder.getAdapterPosition());

            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class DetailsHolder extends RecyclerView.ViewHolder {
        TextView textView;
        ImageView imageView, arrow_right;

        public DetailsHolder(@NonNull View itemView) {
            super(itemView);
            textView = itemView.findViewById(R.id.details_txt);
            imageView = itemView.findViewById(R.id.details_sample);

        }
    }

    public interface ListClickListener {
        void onClick(BodyInfoDetailsModel click_pos, int position);
    }

}
