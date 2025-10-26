package com.example.tobaccojournal;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Cigar {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String brand;        // e.g., Arturo Fuente
    public String name;         // e.g., Hemingway Short Story
    public String wrapperType;  // e.g., Maduro, Natural, Claro
    public int ringGauge;       // numeric thickness
    public float lengthInches;  // length of cigar
    public int strength;        // 1–5 → Light, Med Light, Medium, Med Full, Full
    public int rating;          // personal rating, 1–10
    public String notes;        // impressions, room note, flavors, etc.
    public String imageUri;     // path/URI to attached photo
}
