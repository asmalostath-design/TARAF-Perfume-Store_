package com.example.taraf;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

public class DetailsActivity extends AppCompatActivity {

    // UI Components
    private ImageView imgDetailsPerfume;

    private TextView tvDetailsName;
    private TextView tvDetailsPrice;
    private TextView tvDetailsCategory;
    private TextView tvDetailsSize;
    private TextView tvDetailsDescription;

    private ImageButton btnBack;
    private ImageButton btnEdit;
    private ImageButton btnDelete;

    private Button btnCall;

    // ViewModel
    private PerfumeViewModel viewModel;

    // Selected perfume
    private Perfume currentPerfume;

    private int perfumeId;

    private boolean isDeleting = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_details);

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

        // Initialize views
        initializeViews();

        // Initialize ViewModel
        viewModel = new ViewModelProvider(this)
                .get(PerfumeViewModel.class);

        // Receive perfume ID
        perfumeId = getIntent().getIntExtra(
                "perfume_id",
                -1
        );

        // Check ID
        if (perfumeId == -1) {

            Toast.makeText(
                    this,
                    "Invalid perfume",
                    Toast.LENGTH_SHORT
            ).show();

            finish();

            return;
        }

        // Observe perfume information
        observePerfume();

        // Setup buttons
        setupButtons();
    }

    // Connect XML elements with Java
    private void initializeViews() {

        imgDetailsPerfume = findViewById(
                R.id.imgDetailsPerfume
        );

        tvDetailsName = findViewById(
                R.id.tvDetailsName
        );

        tvDetailsPrice = findViewById(
                R.id.tvDetailsPrice
        );

        tvDetailsCategory = findViewById(
                R.id.tvDetailsCategory
        );

        tvDetailsSize = findViewById(
                R.id.tvDetailsSize
        );

        tvDetailsDescription = findViewById(
                R.id.tvDetailsDescription
        );

        btnBack = findViewById(R.id.btnBack);

        btnEdit = findViewById(R.id.btnEdit);

        btnDelete = findViewById(R.id.btnDelete);

        btnCall = findViewById(R.id.btnCall);
    }

    // Observe the selected perfume
    private void observePerfume() {

        viewModel.getPerfumeById(perfumeId)
                .observe(this, perfume -> {

                    if (perfume != null) {

                        currentPerfume = perfume;

                        displayPerfume(perfume);

                    } else if (!isDeleting) {

                        Toast.makeText(
                                this,
                                "Perfume not found",
                                Toast.LENGTH_SHORT
                        ).show();

                        finish();
                    }
                });
    }

    // Display perfume details
    private void displayPerfume(Perfume perfume) {

        tvDetailsName.setText(
                perfume.getName()
        );

        tvDetailsPrice.setText(
                PerfumeAdapter.formatPrice(
                        perfume.getPrice()
                )
        );

        tvDetailsCategory.setText(
                perfume.getCategory()
        );

        tvDetailsSize.setText(
                perfume.getSize()
        );

        tvDetailsDescription.setText(
                perfume.getDescription()
        );

        // Display perfume image
        PerfumeAdapter.loadImage(
                imgDetailsPerfume,
                perfume.getImage()
        );
    }

    // Setup button actions
    private void setupButtons() {

        // Back Button
        btnBack.setOnClickListener(v -> {

            finish();
        });

        // Edit Button
        btnEdit.setOnClickListener(v -> {

            if (currentPerfume != null && !isDeleting) {

                Intent intent = new Intent(
                        DetailsActivity.this,
                        AddEditActivity.class
                );

                intent.putExtra(
                        "perfume_id",
                        currentPerfume.getId()
                );

                startActivity(intent);
            }
        });

        // Delete Button
        btnDelete.setOnClickListener(v -> {

            if (currentPerfume != null && !isDeleting) {

                showDeleteDialog();
            }
        });

        // Call Button
        btnCall.setOnClickListener(v -> {

            callStore();
        });
    }

    // Show delete confirmation dialog
    private void showDeleteDialog() {

        new AlertDialog.Builder(this)

                .setTitle("Delete Perfume")

                .setMessage(
                        "Are you sure you want to delete "
                                + currentPerfume.getName()
                                + "?"
                )

                .setPositiveButton(
                        "Delete",
                        (dialog, which) -> {

                            deletePerfume();
                        }
                )

                .setNegativeButton(
                        "Cancel",
                        (dialog, which) -> {

                            dialog.dismiss();
                        }
                )

                .show();
    }

    // Delete perfume from Room Database
    private void deletePerfume() {

        isDeleting = true;

        btnDelete.setEnabled(false);

        viewModel.delete(currentPerfume)
                .observe(this, success -> {

                    if (Boolean.TRUE.equals(success)) {

                        Toast.makeText(
                                this,
                                "Perfume deleted successfully",
                                Toast.LENGTH_SHORT
                        ).show();

                        finish();

                    } else {

                        isDeleting = false;

                        btnDelete.setEnabled(true);

                        Toast.makeText(
                                this,
                                "Failed to delete perfume",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                });
    }

    // Open phone dialer using Implicit Intent
    private void callStore() {

        String phoneNumber = "0500000000";

        Intent intent = new Intent(
                Intent.ACTION_DIAL
        );

        intent.setData(
                Uri.parse("tel:" + phoneNumber)
        );

        try {

            startActivity(intent);

        } catch (ActivityNotFoundException e) {

            Toast.makeText(
                    this,
                    "No phone application found",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}