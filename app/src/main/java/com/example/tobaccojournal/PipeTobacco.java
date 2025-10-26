package com.example.tobaccojournal;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class PipeTobacco {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String brand;        // e.g., Peterson
    public String blend;        // e.g., Sherlock Holmes
    public String style;        // e.g., English, Aromatic, Va/Per
    public String flavoring;    // e.g., Vanilla, None
    public String cut;          // e.g., Ribbon, Flake, Plug
    public RoomNote roomNote;   // stores pleasantness + strength
    public String strains;      // e.g., Virginia, Latakia, Cavendish
}
