package com.example.taraf;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

public class AddEditActivity extends AppCompatActivity {

    // UI Components
    private ImageButton btnBack;

    private ImageView imgSelectedPerfume;

    private Button btnChangePhoto;
    private Button btnSave;

    private TextView tvAddEditTitle;

    private EditText etName;
    private EditText etPrice;
    private EditText etDescription;

    private Spinner spSize;
    private Spinner spCategory;

    // ViewModel
    private PerfumeViewModel viewModel;

    // Perfume data
    private int perfumeId = -1;

    private String selectedImage = "";

    private boolean isEditMode = false;

    private boolean dataLoaded = false;

    // Image picker
    private final ActivityResultLauncher<String[]> imagePicker =
            registerForActivityResult(
                    new ActivityResultContracts.OpenDocument(),
                    uri -> {

                        if (uri != null) {

                            selectImage(uri);
                        }
                    }
            );

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_add_edit);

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

        // Check add or edit mode
        isEditMode = perfumeId != -1;

        // Restore selected image after rotation
        if (savedInstanceState != null) {

            selectedImage = savedInstanceState.getString(
                    "selected_image",
                    ""
            );

            dataLoaded = savedInstanceState.getBoolean(
                    "data_loaded",
                    false
            );

            if (!selectedImage.isEmpty()) {

                PerfumeAdapter.loadImage(
                        imgSelectedPerfume,
                        selectedImage
                );
            }
        }

        // Setup screen
        if (isEditMode) {

            tvAddEditTitle.setText(
                    R.string.edit_perfume
            );

            btnSave.setText(
                    R.string.save_changes
            );

            if (!dataLoaded) {

                btnSave.setEnabled(false);
                btnChangePhoto.setEnabled(false);

                loadPerfumeData();
            }

        } else {

            tvAddEditTitle.setText(
                    R.string.add_perfume
            );

            btnSave.setText(
                    R.string.save_perfume
            );
        }

        // Setup buttons
        setupButtons();
    }

    // Connect XML with Java
    private void initializeViews() {

        btnBack = findViewById(
                R.id.btnBack
        );

        imgSelectedPerfume = findViewById(
                R.id.imgSelectedPerfume
        );

        btnChangePhoto = findViewById(
                R.id.btnChangePhoto
        );

        btnSave = findViewById(
                R.id.btnSave
        );

        tvAddEditTitle = findViewById(
                R.id.tvAddEditTitle
        );

        etName = findViewById(
                R.id.etName
        );

        etPrice = findViewById(
                R.id.etPrice
        );

        etDescription = findViewById(
                R.id.etDescription
        );

        spSize = findViewById(
                R.id.spSize
        );

        spCategory = findViewById(
                R.id.spCategory
        );
    }

    // Setup buttons
    private void setupButtons() {

        // Back button
        btnBack.setOnClickListener(v -> {

            finish();
        });

        // Change photo button
        btnChangePhoto.setOnClickListener(v -> {

            openImagePicker();
        });

        // Click on image
        imgSelectedPerfume.setOnClickListener(v -> {

            if (btnChangePhoto.isEnabled()) {

                openImagePicker();
            }
        });

        // Save button
        btnSave.setOnClickListener(v -> {

            savePerfume();
        });
    }

    // Open image picker
    private void openImagePicker() {

        try {

            imagePicker.launch(
                    new String[]{"image/*"}
            );

        } catch (android.content.ActivityNotFoundException e) {

            Toast.makeText(
                    this,
                    "No image picker available",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    // Display selected image
    private void selectImage(Uri uri) {

        try {

            // Keep image permission after restarting
            getContentResolver()
                    .takePersistableUriPermission(
                            uri,
                            Intent.FLAG_GRANT_READ_URI_PERMISSION
                    );

            selectedImage = uri.toString();

            PerfumeAdapter.loadImage(
                    imgSelectedPerfume,
                    selectedImage
            );

            Toast.makeText(
                    this,
                    "Image selected successfully",
                    Toast.LENGTH_SHORT
            ).show();

        } catch (SecurityException e) {

            Toast.makeText(
                    this,
                    "Unable to access this image. Choose another image.",
                    Toast.LENGTH_LONG
            ).show();
        }
    }

    // Load existing perfume for editing
    private void loadPerfumeData() {

        viewModel.getPerfumeById(perfumeId)
                .observe(this, perfume -> {

                    if (perfume == null) {

                        Toast.makeText(
                                this,
                                "Perfume not found",
                                Toast.LENGTH_SHORT
                        ).show();

                        finish();

                        return;
                    }

                    if (dataLoaded) {

                        return;
                    }

                    dataLoaded = true;

                    // Display existing name
                    etName.setText(
                            perfume.getName()
                    );

                    // Display existing price
                    etPrice.setText(
                            String.valueOf(
                                    perfume.getPrice()
                            )
                    );

                    // Display existing description
                    etDescription.setText(
                            perfume.getDescription()
                    );

                    // Display existing size
                    setSpinnerValue(
                            spSize,
                            perfume.getSize()
                    );

                    // Display existing category
                    setSpinnerValue(
                            spCategory,
                            perfume.getCategory()
                    );

                    // Display existing image
                    selectedImage = perfume.getImage();

                    PerfumeAdapter.loadImage(
                            imgSelectedPerfume,
                            selectedImage
                    );

                    btnSave.setEnabled(true);

                    btnChangePhoto.setEnabled(true);
                });
    }

    // Select spinner value
    private void setSpinnerValue(
            Spinner spinner,
            String value) {

        for (int i = 0; i < spinner.getCount(); i++) {

            String item = spinner
                    .getItemAtPosition(i)
                    .toString();

            if (item.equalsIgnoreCase(value)) {

                spinner.setSelection(i);

                break;
            }
        }
    }

    // Save perfume
    private void savePerfume() {

        String name = etName.getText()
                .toString()
                .trim();

        String priceText = etPrice.getText()
                .toString()
                .trim();

        String description = etDescription.getText()
                .toString()
                .trim();

        String size = spSize.getSelectedItem()
                .toString();

        String category = spCategory.getSelectedItem()
                .toString();

        // Validate name
        if (name.isEmpty()) {

            etName.setError(
                    "Please enter perfume name"
            );

            etName.requestFocus();

            return;
        }

        // Validate price
        if (priceText.isEmpty()) {

            etPrice.setError(
                    "Please enter perfume price"
            );

            etPrice.requestFocus();

            return;
        }

        double price;

        try {

            price = Double.parseDouble(
                    priceText.replace(',', '.')
                            .replace('٫', '.')
            );

        } catch (NumberFormatException e) {

            etPrice.setError(
                    "Please enter a valid price"
            );

            etPrice.requestFocus();

            return;
        }

        // Validate positive price
        if (price <= 0 || Double.isInfinite(price)
                || Double.isNaN(price)) {

            etPrice.setError(
                    "Price must be greater than zero"
            );

            etPrice.requestFocus();

            return;
        }

        // Validate description
        if (description.isEmpty()) {

            etDescription.setError(
                    "Please enter a description"
            );

            etDescription.requestFocus();

            return;
        }

        // Validate image
        if (selectedImage == null ||
                selectedImage.isEmpty()) {

            Toast.makeText(
                    this,
                    "Please select a perfume image",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        // Create perfume object
        Perfume perfume = new Perfume(
                name,
                price,
                size,
                category,
                description,
                selectedImage
        );

        // Prevent repeated clicks
        btnSave.setEnabled(false);

        if (isEditMode) {

            // Update existing perfume
            perfume.setId(perfumeId);

            viewModel.update(perfume)
                    .observe(this, success -> {

                        if (Boolean.TRUE.equals(success)) {

                            Toast.makeText(
                                    this,
                                    "Perfume updated successfully",
                                    Toast.LENGTH_SHORT
                            ).show();

                            finish();

                        } else {

                            btnSave.setEnabled(true);

                            Toast.makeText(
                                    this,
                                    "Failed to update perfume",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    });

        } else {

            // Insert new perfume
            viewModel.insert(perfume)
                    .observe(this, success -> {

                        if (Boolean.TRUE.equals(success)) {

                            Toast.makeText(
                                    this,
                                    "Perfume added successfully",
                                    Toast.LENGTH_SHORT
                            ).show();

                            finish();

                        } else {

                            btnSave.setEnabled(true);

                            Toast.makeText(
                                    this,
                                    "Failed to add perfume",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    });
        }
    }

    // Save temporary data during screen rotation
    @Override
    protected void onSaveInstanceState(Bundle outState) {

        outState.putString(
                "selected_image",
                selectedImage
        );

        outState.putBoolean(
                "data_loaded",
                dataLoaded
        );

        super.onSaveInstanceState(outState);
    }
}