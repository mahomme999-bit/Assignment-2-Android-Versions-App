package com.example.androidversions;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AndroidVersionAdapter extends RecyclerView.Adapter<AndroidVersionAdapter.ViewHolder> {

    private final List<AndroidVersion> versionList;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(AndroidVersion item);
    }

    public AndroidVersionAdapter(List<AndroidVersion> versionList, OnItemClickListener listener) {
        this.versionList = versionList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_android_version, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        AndroidVersion item = versionList.get(position);
        holder.tvCodeName.setText(item.getCodeName());
        holder.tvVersionNumber.setText(item.getVersion());
        holder.ivVersionIcon.setImageResource(item.getImageResId());

        // Alternate row colors: #FFFFFF for even, #E8F3F1 for odd
        if (position % 2 == 0) {
            holder.cardViewItem.setCardBackgroundColor(Color.parseColor("#FFFFFF"));
        } else {
            holder.cardViewItem.setCardBackgroundColor(Color.parseColor("#E8F3F1"));
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(item);
            }
        });
    }

    @Override
    public int getItemCount() {
        return versionList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        CardView cardViewItem;
        ImageView ivVersionIcon;
        TextView tvCodeName;
        TextView tvVersionNumber;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            cardViewItem = itemView.findViewById(R.id.cardViewItem);
            ivVersionIcon = itemView.findViewById(R.id.ivVersionIcon);
            tvCodeName = itemView.findViewById(R.id.tvCodeName);
            tvVersionNumber = itemView.findViewById(R.id.tvVersionNumber);
        }
    }
}
