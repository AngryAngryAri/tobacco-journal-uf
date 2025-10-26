package com.example.tobaccojournal;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface CigarDao {

    @Insert
    void insert(Cigar cigar);

    @Update
    void update(Cigar cigar);

    @Delete
    void delete(Cigar cigar);

    @Query("SELECT * FROM Cigar ORDER BY brand ASC, name ASC")
    List<Cigar> getAllCigars();

    @Query("SELECT * FROM Cigar WHERE id = :id")
    Cigar getById(int id);
}

