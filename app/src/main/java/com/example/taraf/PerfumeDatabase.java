package com.example.taraf;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(
        entities = {Perfume.class},
        version = 1,
        exportSchema = false
)
public abstract class PerfumeDatabase extends RoomDatabase {

    private static volatile PerfumeDatabase INSTANCE;

    // DAO
    public abstract PerfumeDao perfumeDao();

    // Background thread for database operations
    public static final ExecutorService databaseWriteExecutor =
            Executors.newSingleThreadExecutor();

    // Get database instance
    public static PerfumeDatabase getInstance(Context context) {

        if (INSTANCE == null) {

            synchronized (PerfumeDatabase.class) {

                if (INSTANCE == null) {

                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    PerfumeDatabase.class,
                                    "taraf_database"
                            )
                            .addCallback(databaseCallback)
                            .build();
                }
            }
        }

        return INSTANCE;
    }

    // Add default perfumes only when database is created
    private static final RoomDatabase.Callback databaseCallback =
            new RoomDatabase.Callback() {

                @Override
                public void onCreate(
                        @NonNull SupportSQLiteDatabase db) {

                    super.onCreate(db);

                    String sql = "INSERT INTO perfumes " +
                            "(name, price, size, category, " +
                            "description, image) " +
                            "VALUES (?, ?, ?, ?, ?, ?)";

                    // Rose
                    db.execSQL(sql, new Object[]{
                            "Rose",
                            45.0,
                            "50 ml",
                            "Floral",
                            "Damask rose with a hint of musk. " +
                                    "A soft and elegant fragrance.",
                            "perfume_rose"
                    });

                    // Oud
                    db.execSQL(sql, new Object[]{
                            "Oud",
                            60.0,
                            "100 ml",
                            "Woody",
                            "A luxurious woody fragrance with " +
                                    "rich oud and warm oriental notes.",
                            "perfume_oud"
                    });

                    // Musk
                    db.execSQL(sql, new Object[]{
                            "Musk",
                            39.0,
                            "75 ml",
                            "Musky",
                            "A clean and delicate white musk " +
                                    "with soft floral notes.",
                            "perfume_musk"
                    });

                    // Amber
                    db.execSQL(sql, new Object[]{
                            "Amber",
                            55.0,
                            "100 ml",
                            "Amber",
                            "A warm amber fragrance with " +
                                    "sweet and sensual vanilla notes.",
                            "perfume_amber"
                    });
                }
            };
}