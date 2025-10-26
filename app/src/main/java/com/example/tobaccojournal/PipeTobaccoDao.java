package com.example.tobaccojournal;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface PipeTobaccoDao {

    @Insert
    void insert(PipeTobacco tobacco);

    @Update
    void update(PipeTobacco tobacco);

    @Delete
    void delete(PipeTobacco tobacco);

    @Query("SELECT * FROM PipeTobacco ORDER BY brand ASC, blend ASC")
    List<PipeTobacco> getAllTobaccos();

    @Query("SELECT * FROM PipeTobacco WHERE id = :id")
    PipeTobacco getById(int id);
}
