package com.example.taraf;

import android.app.Application;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.List;

public class PerfumeRepository {

    private final PerfumeDao perfumeDao;
    private final LiveData<List<Perfume>> allPerfumes;

    // Constructor
    public PerfumeRepository(Application application) {

        PerfumeDatabase database =
                PerfumeDatabase.getInstance(application);

        perfumeDao = database.perfumeDao();

        allPerfumes = perfumeDao.getAllPerfumes();
    }

    // Get all perfumes
    public LiveData<List<Perfume>> getAllPerfumes() {

        return allPerfumes;
    }

    // Get perfume by ID
    public LiveData<Perfume> getPerfumeById(int id) {

        return perfumeDao.getPerfumeById(id);
    }

    // Search perfumes
    public LiveData<List<Perfume>> searchPerfumes(String keyword) {

        return perfumeDao.searchPerfumes(keyword);
    }

    // Insert perfume
    public LiveData<Boolean> insert(Perfume perfume) {

        MutableLiveData<Boolean> result =
                new MutableLiveData<>();

        PerfumeDatabase.databaseWriteExecutor.execute(() -> {

            try {

                long id = perfumeDao.insert(perfume);
                result.postValue(id > 0);

            } catch (RuntimeException e) {

                result.postValue(false);
            }
        });

        return result;
    }

    // Update perfume
    public LiveData<Boolean> update(Perfume perfume) {

        MutableLiveData<Boolean> result =
                new MutableLiveData<>();

        PerfumeDatabase.databaseWriteExecutor.execute(() -> {

            try {

                int rows = perfumeDao.update(perfume);
                result.postValue(rows > 0);

            } catch (RuntimeException e) {

                result.postValue(false);
            }
        });

        return result;
    }

    // Delete perfume
    public LiveData<Boolean> delete(Perfume perfume) {

        MutableLiveData<Boolean> result =
                new MutableLiveData<>();

        PerfumeDatabase.databaseWriteExecutor.execute(() -> {

            try {

                int rows = perfumeDao.delete(perfume);
                result.postValue(rows > 0);

            } catch (RuntimeException e) {

                result.postValue(false);
            }
        });

        return result;
    }
}