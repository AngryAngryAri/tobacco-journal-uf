package com.example.tobaccojournal;

import androidx.room.TypeConverter;

public class AttributeConverter {

    // --- RoomNote Converters ---
    @TypeConverter
    public static String fromRoomNote(RoomNote note) {
        if (note == null) return null;
        // Store as "pleasantness,strength"
        return note.getPleasantness() + "," + note.getStrength();
    }

    @TypeConverter
    public static RoomNote toRoomNote(String data) {
        if (data == null || data.isEmpty()) return null;
        String[] parts = data.split(",");
        try {
            int pleasantness = Integer.parseInt(parts[0]);
            int strength = Integer.parseInt(parts[1]);
            return new RoomNote(pleasantness, strength);
        } catch (Exception e) {
            return null;
        }
    }
}
