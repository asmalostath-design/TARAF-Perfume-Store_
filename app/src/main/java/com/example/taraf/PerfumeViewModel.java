package com.example.taraf;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;

import java.util.List;

public class PerfumeViewModel extends AndroidViewModel {

    private final PerfumeRepository repository;

    private final LiveData<List<Perfume>> allPerfumes;

    private final MutableLiveData<String> searchQuery =
            new MutableLiveData<>("");

    private final LiveData<List<Perfume>> searchResults;

    // Constructor
    public PerfumeViewModel(@NonNull Application application) {

        super(application);

        repository = new PerfumeRepository(application);

        allPerfumes = repository.getAllPerfumes();

        // Automatically update search results
        searchResults = Transformations.switchMap(
                searchQuery, keyword -> {

                    if (keyword == null ||
                            keyword.trim().isEmpty()) {

                        return allPerfumes;
                    }

                    return repository.searchPerfumes(
                            keyword.trim()
                    );
                });
    }

    // Get all perfumes
    public LiveData<List<Perfume>> getAllPerfumes() {

        return allPerfumes;
    }

    // Get perfume by ID
    public LiveData<Perfume> getPerfumeById(int id) {

        return repository.getPerfumeById(id);
    }

    // Insert perfume
    public LiveData<Boolean> insert(Perfume perfume) {

        return repository.insert(perfume);
    }

    // Update perfume
    public LiveData<Boolean> update(Perfume perfume) {

        return repository.update(perfume);
    }

    // Delete perfume
    public LiveData<Boolean> delete(Perfume perfume) {

        return repository.delete(perfume);
    }

    // Set search keyword
    public void setSearchQuery(String keyword) {

        searchQuery.setValue(keyword);
    }

    // Get search results
    public LiveData<List<Perfume>> getSearchResults() {

        return searchResults;
    }
}