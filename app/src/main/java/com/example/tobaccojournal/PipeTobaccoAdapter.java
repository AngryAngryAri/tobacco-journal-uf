package com.example.tobaccojournal;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class PipeTobaccoAdapter extends RecyclerView.Adapter<PipeTobaccoAdapter.PipeTobaccoViewHolder> {

    private Context context;
    private List<PipeTobacco> pipeTobaccoList;

    public PipeTobaccoAdapter(Context context, List<PipeTobacco> pipeTobaccoList) {
        this.context = context;
        this.pipeTobaccoList = pipeTobaccoList;
    }

    @NonNull
    @Override
    public PipeTobaccoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_pipe_tobacco, parent, false);
        return new PipeTobaccoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PipeTobaccoViewHolder holder, int position) {
        PipeTobacco pipeTobacco = pipeTobaccoList.get(position);

        holder.textBrand.setText(pipeTobacco.brand);
        holder.textBlend.setText(pipeTobacco.blend);
        holder.textStyle.setText(pipeTobacco.style);
        holder.textFlavoring.setText(pipeTobacco.flavoring);
        holder.textCut.setText(pipeTobacco.cut);
        holder.textStrains.setText(pipeTobacco.strains);

        if (pipeTobacco.roomNote != null) {
            // Strength stars
            holder.textStrength.setText(
                    context.getString(R.string.label_strength) + ": " +
                            pipeTobacco.roomNote.getStrengthStars()
            );

            // Pleasantness stars
            holder.textRoomNote.setText(
                    context.getString(R.string.label_pleasantness) + ": " +
                            pipeTobacco.roomNote.getPleasantnessStars()
            );

            // Combined evaluation (uses strings.xml labels)
            holder.textEvaluation.setText(pipeTobacco.roomNote.getCombinedLabel(context));
        } else {
            holder.textStrength.setText(context.getString(R.string.label_strength) + ": N/A");
            holder.textRoomNote.setText(context.getString(R.string.label_pleasantness) + ": N/A");
            holder.textEvaluation.setText(context.getString(R.string.label_evaluation) + ": N/A");
        }
    }

    @Override
    public int getItemCount() {
        return pipeTobaccoList != null ? pipeTobaccoList.size() : 0;
    }

    public void setPipeTobaccoList(List<PipeTobacco> pipeTobaccoList) {
        this.pipeTobaccoList = pipeTobaccoList;
        notifyDataSetChanged();
    }

    static class PipeTobaccoViewHolder extends RecyclerView.ViewHolder {
        TextView textBrand, textBlend, textStyle, textFlavoring,
                textCut, textStrength, textRoomNote, textStrains, textEvaluation;

        public PipeTobaccoViewHolder(@NonNull View itemView) {
            super(itemView);
            textBrand = itemView.findViewById(R.id.textBrand);
            textBlend = itemView.findViewById(R.id.textBlend);
            textStyle = itemView.findViewById(R.id.textStyle);
            textFlavoring = itemView.findViewById(R.id.textFlavoring);
            textCut = itemView.findViewById(R.id.textCut);
            textStrength = itemView.findViewById(R.id.textStrength);
            textRoomNote = itemView.findViewById(R.id.textRoomNote);
            textStrains = itemView.findViewById(R.id.textStrains);
            textEvaluation = itemView.findViewById(R.id.textEvaluation);
        }
    }
}
