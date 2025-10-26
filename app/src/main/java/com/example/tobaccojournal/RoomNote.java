package com.example.tobaccojournal;

import android.content.Context;

import androidx.annotation.NonNull;

public class RoomNote {

    private int pleasantness; // 1–5
    private int strength;     // 1–5

    public RoomNote(int pleasantness, int strength) {
        this.pleasantness = pleasantness;
        this.strength = strength;
    }

    public int getPleasantness() {
        return pleasantness;
    }

    public void setPleasantness(int pleasantness) {
        this.pleasantness = pleasantness;
    }

    public int getStrength() {
        return strength;
    }

    public void setStrength(int strength) {
        this.strength = strength;
    }

    // Friendly label for pleasantness from strings.xml
    public String getPleasantnessLabel(Context context) {
        switch (pleasantness) {
            case 1: return context.getString(R.string.pleasantness_disagreeable);
            case 2: return context.getString(R.string.pleasantness_bothersome);
            case 3: return context.getString(R.string.pleasantness_tolerable);
            case 4: return context.getString(R.string.pleasantness_enticing);
            case 5: return context.getString(R.string.pleasantness_splendid);
            default: return context.getString(R.string.unknown);
        }
    }

    // Friendly label for strength from strings.xml
    public String getStrengthLabel(Context context) {
        switch (strength) {
            case 1: return context.getString(R.string.strength_elusive);
            case 2: return context.getString(R.string.strength_subliminal);
            case 3: return context.getString(R.string.strength_present);
            case 4: return context.getString(R.string.strength_robust);
            case 5: return context.getString(R.string.strength_heady);
            default: return context.getString(R.string.unknown);
        }
    }

    // Build a star string (★ filled, ☆ empty)
    private String getStars(int value) {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= 5; i++) {
            sb.append(i <= value ? "★" : "☆");
        }
        return sb.toString();
    }

    public String getPleasantnessStars() {
        return getStars(pleasantness);
    }

    public String getStrengthStars() {
        return getStars(strength);
    }

    // Combined evaluation like "Present and Splendid"
    public String getCombinedLabel(Context context) {
        return getStrengthLabel(context) + " and " + getPleasantnessLabel(context);
    }

    @NonNull
    public String toString(Context context) {
        return "Strength: " + getStrengthStars() + "\n" +
                "Pleasantness: " + getPleasantnessStars() + "\n" +
                getCombinedLabel(context);
    }
}
