package com.example.taraf;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface PerfumeDao {

    // Insert a new perfume
    @Insert
    long insert(Perfume perfume);

    // Update an existing perfume
    @Update
    int update(Perfume perfume);

    // Delete a perfume
    @Delete
    int delete(Perfume perfume);

    // Get all perfumes
    @Query("SELECT * FROM perfumes ORDER BY id ASC")
    LiveData<List<Perfume>> getAllPerfumes();

    // Get a perfume by ID
    @Query("SELECT * FROM perfumes WHERE id = :perfumeId")
    LiveData<Perfume> getPerfumeById(int perfumeId);

    // Search perfumes
    @Query("SELECT * FROM perfumes WHERE name LIKE '%' || :keyword || '%' " +
            "OR category LIKE '%' || :keyword || '%' ORDER BY id ASC")
    LiveData<List<Perfume>> searchPerfumes(String keyword);
}