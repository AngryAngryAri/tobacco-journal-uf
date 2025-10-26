package com.example.tobaccojournal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CigarAdapter extends RecyclerView.Adapter<CigarAdapter.CigarViewHolder> {

    private List<Cigar> cigarList;

    public CigarAdapter(List<Cigar> cigarList) {
        this.cigarList = cigarList;
    }

    @NonNull
    @Override
    public CigarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_cigar, parent, false);
        return new CigarViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CigarViewHolder holder, int position) {
        Cigar cigar = cigarList.get(position);
        holder.textBrand.setText(cigar.brand);
        holder.textName.setText(cigar.name);
        holder.textRating.setText("Rating: " + cigar.rating);
    }

    @Override
    public int getItemCount() {
        return cigarList.size();
    }

    public void updateList(List<Cigar> newList) {
        this.cigarList = newList;
        notifyDataSetChanged();
    }


    public static class CigarViewHolder extends RecyclerView.ViewHolder {
        TextView textBrand, textName, textRating;

        public CigarViewHolder(@NonNull View itemView) {
            super(itemView);
            textBrand = itemView.findViewById(R.id.textBrand);
            textName = itemView.findViewById(R.id.textName);
            textRating = itemView.findViewById(R.id.textRating);
        }

    }
}


