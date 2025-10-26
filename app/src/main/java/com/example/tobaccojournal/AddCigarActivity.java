package com.example.tobaccojournal;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import java.util.concurrent.Executors;

public class AddCigarActivity extends AppCompatActivity {

    private CigarDatabase db;
    private Uri selectedPhotoUri = null;

    // Launcher for picking photo from gallery
    private final ActivityResultLauncher<Intent> pickPhotoLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    selectedPhotoUri = result.getData().getData();
                    ImageView imageView = findViewById(R.id.imageCigar);
                    imageView.setImageURI(selectedPhotoUri);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_cigar);

        db = CigarDatabase.getDatabase(this);

        // --- Inputs ---
        EditText editBrand = findViewById(R.id.editCigarBrand);
        EditText editName = findViewById(R.id.editCigarName);
        EditText editRingGauge = findViewById(R.id.editCigarRingGauge);
        EditText editLength = findViewById(R.id.editCigarLength);
        Spinner spinnerStrength = findViewById(R.id.spinnerCigarStrength);
        EditText editWrapper = findViewById(R.id.editCigarWrapper);
        EditText editRating = findViewById(R.id.editCigarRating);
        EditText editNotes = findViewById(R.id.editCigarNotes);
        ImageView imageCigar = findViewById(R.id.imageCigar);

        // Strength spinner setup (cigar-specific)
        ArrayAdapter<CharSequence> adapterStrength = ArrayAdapter.createFromResource(
                this,
                R.array.cigar_strength_options,   // defined in strings.xml
                android.R.layout.simple_spinner_item
        );
        adapterStrength.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStrength.setAdapter(adapterStrength);

        // --- Pick photo button ---
        Button buttonPickPhoto = findViewById(R.id.buttonPickPhoto);
        buttonPickPhoto.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            pickPhotoLauncher.launch(intent);
        });

        // --- Save button ---
        Button buttonSave = findViewById(R.id.buttonSaveCigar);
        buttonSave.setOnClickListener(v -> {
            String brand = editBrand.getText().toString().trim();
            String name = editName.getText().toString().trim();
            int ringGauge = safeParseInt(editRingGauge.getText().toString());
            float lengthInches = safeParseFloat(editLength.getText().toString());
            int strengthVal = spinnerStrength.getSelectedItemPosition() + 1; // 1–5
            String wrapperType = editWrapper.getText().toString().trim();
            int rating = safeParseInt(editRating.getText().toString());
            String notes = editNotes.getText().toString().trim();
            String imageUri = (selectedPhotoUri != null) ? selectedPhotoUri.toString() : null;

            Cigar cigar = new Cigar();
            cigar.brand = brand;
            cigar.name = name;
            cigar.ringGauge = ringGauge;
            cigar.lengthInches = lengthInches;
            cigar.strength = strengthVal;
            cigar.wrapperType = wrapperType;
            cigar.rating = rating;
            cigar.notes = notes;
            cigar.imageUri = imageUri;

            Executors.newSingleThreadExecutor().execute(() -> {
                db.cigarDao().insert(cigar);
                runOnUiThread(() -> {
                    Toast.makeText(this, "Cigar added!", Toast.LENGTH_SHORT).show();
                    finish();
                });
            });
        });
    }

    private int safeParseInt(String s) {
        try {
            return Integer.parseInt(s);
        } catch (Exception e) {
            return 0;
        }
    }

    private float safeParseFloat(String s) {
        try {
            return Float.parseFloat(s);
        } catch (Exception e) {
            return 0f;
        }
    }
}
