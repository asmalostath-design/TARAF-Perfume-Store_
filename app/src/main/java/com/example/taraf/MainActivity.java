package com.example.taraf;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    // UI Components
    private RecyclerView rvPerfumes;

    private ImageButton btnGrid;
    private ImageButton btnList;

    private Button btnAddPerfume;

    private EditText etSearch;

    private TextView tvEmpty;

    // Adapter and ViewModel
    private PerfumeAdapter adapter;

    private PerfumeViewModel viewModel;

    // SharedPreferences
    private SharedPreferences preferences;

    private static final String PREF_NAME =
            "TarafPreferences";

    private static final String KEY_GRID =
            "isGrid";

    private boolean isGrid;

    // Current displayed perfumes
    private List<Perfume> currentPerfumes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        // Handle system bars
        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                }
        );

        // Initialize UI components
        initializeViews();

        // Initialize SharedPreferences
        preferences = getSharedPreferences(
                PREF_NAME,
                MODE_PRIVATE
        );

        // Load saved layout
        isGrid = preferences.getBoolean(
                KEY_GRID,
                true
        );

        // Initialize ViewModel
        viewModel = new ViewModelProvider(this)
                .get(PerfumeViewModel.class);

        // Setup RecyclerView
        setupRecyclerView();

        // Observe LiveData
        observePerfumes();

        // Setup buttons
        setupButtons();

        // Setup search
        setupSearch();
    }

    // Connect XML views with Java
    private void initializeViews() {

        rvPerfumes = findViewById(R.id.rvPerfumes);

        btnGrid = findViewById(R.id.btnGrid);

        btnList = findViewById(R.id.btnList);

        btnAddPerfume = findViewById(
                R.id.btnAddPerfume
        );

        etSearch = findViewById(R.id.etSearch);

        tvEmpty = findViewById(R.id.tvEmpty);
    }

    // Setup RecyclerView
    private void setupRecyclerView() {

        if (isGrid) {

            rvPerfumes.setLayoutManager(
                    new GridLayoutManager(this, 2)
            );

        } else {

            rvPerfumes.setLayoutManager(
                    new LinearLayoutManager(this)
            );
        }

        // Create adapter
        adapter = new PerfumeAdapter(
                isGrid,
                perfume -> {

                    Intent intent = new Intent(
                            MainActivity.this,
                            DetailsActivity.class
                    );

                    intent.putExtra(
                            "perfume_id",
                            perfume.getId()
                    );

                    startActivity(intent);
                }
        );

        rvPerfumes.setAdapter(adapter);

        // Restore current data after layout change
        if (currentPerfumes != null) {

            adapter.setPerfumes(currentPerfumes);
        }

        updateLayoutButtons();
    }

    // Observe perfume data
    private void observePerfumes() {

        viewModel.getSearchResults().observe(
                this,
                perfumes -> {

                    currentPerfumes = perfumes;

                    adapter.setPerfumes(perfumes);

                    if (perfumes == null ||
                            perfumes.isEmpty()) {

                        tvEmpty.setVisibility(View.VISIBLE);

                        rvPerfumes.setVisibility(View.GONE);

                    } else {

                        tvEmpty.setVisibility(View.GONE);

                        rvPerfumes.setVisibility(View.VISIBLE);
                    }
                }
        );
    }

    // Setup button actions
    private void setupButtons() {

        // Grid View
        btnGrid.setOnClickListener(v -> {

            if (!isGrid) {

                isGrid = true;

                saveLayoutPreference();

                setupRecyclerView();

                Toast.makeText(
                        this,
                        "Grid View",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        // List View
        btnList.setOnClickListener(v -> {

            if (isGrid) {

                isGrid = false;

                saveLayoutPreference();

                setupRecyclerView();

                Toast.makeText(
                        this,
                        "List View",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        // Add new perfume
        btnAddPerfume.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    AddEditActivity.class
            );

            startActivity(intent);
        });
    }

    // Save layout preference
    private void saveLayoutPreference() {

        preferences.edit()
                .putBoolean(KEY_GRID, isGrid)
                .apply();
    }

    // Highlight selected layout button
    private void updateLayoutButtons() {

        if (isGrid) {

            btnGrid.setAlpha(1.0f);

            btnList.setAlpha(0.6f);

        } else {

            btnGrid.setAlpha(0.6f);

            btnList.setAlpha(1.0f);
        }
    }

    // Search perfumes
    private void setupSearch() {

        etSearch.addTextChangedListener(
                new TextWatcher() {

                    @Override
                    public void beforeTextChanged(
                            CharSequence s,
                            int start,
                            int count,
                            int after) {
                    }

                    @Override
                    public void onTextChanged(
                            CharSequence s,
                            int start,
                            int before,
                            int count) {

                        viewModel.setSearchQuery(
                                s.toString()
                        );
                    }

                    @Override
                    public void afterTextChanged(
                            Editable s) {
                    }
                }
        );
    }
}