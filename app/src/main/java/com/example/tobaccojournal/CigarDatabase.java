package com.example.tobaccojournal;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

@Database(
        entities = {Cigar.class, PipeTobacco.class},
        version = 1
)
@TypeConverters({AttributeConverter.class})
public abstract class CigarDatabase extends RoomDatabase {

    private static volatile CigarDatabase INSTANCE;

    public abstract CigarDao cigarDao();
    public abstract PipeTobaccoDao pipeTobaccoDao();

    public static CigarDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (CigarDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            CigarDatabase.class,
                            "cigar_database"
                    ).fallbackToDestructiveMigration().build();
                }
            }
        }
        return INSTANCE;
    }
}

