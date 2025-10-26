package com.example.tobaccojournal;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.concurrent.Executors;

public class AddPipeTobaccoActivity extends AppCompatActivity {

    private CigarDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_pipe_tobacco);

        db = CigarDatabase.getDatabase(this);

        // --- Regular EditTexts ---
        EditText editBrand = findViewById(R.id.editBrand);
        EditText editBlend = findViewById(R.id.editBlend);
        EditText editStyle = findViewById(R.id.editStyle);
        EditText editFlavoring = findViewById(R.id.editFlavoring);
        EditText editCut = findViewById(R.id.editCut);
        EditText editStrains = findViewById(R.id.editStrains);

        // --- Spinners for RoomNote ---
        Spinner spinnerPleasantness = findViewById(R.id.spinnerPleasantness);
        Spinner spinnerStrength = findViewById(R.id.spinnerStrength);

        // Setup adapters for spinners
        ArrayAdapter<CharSequence> adapterPleasantness = ArrayAdapter.createFromResource(
                this,
                R.array.pleasantness_options,
                android.R.layout.simple_spinner_item
        );
        adapterPleasantness.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPleasantness.setAdapter(adapterPleasantness);

        ArrayAdapter<CharSequence> adapterStrength = ArrayAdapter.createFromResource(
                this,
                R.array.strength_options,
                android.R.layout.simple_spinner_item
        );
        adapterStrength.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStrength.setAdapter(adapterStrength);

        // --- Save Button ---
        Button buttonSave = findViewById(R.id.buttonSaveTobacco);
        buttonSave.setOnClickListener(v -> {
            String brand = editBrand.getText().toString().trim();
            String blend = editBlend.getText().toString().trim();
            String style = editStyle.getText().toString().trim();
            String flavoring = editFlavoring.getText().toString().trim();
            String cut = editCut.getText().toString().trim();
            String strains = editStrains.getText().toString().trim();

            int pleasantnessVal = spinnerPleasantness.getSelectedItemPosition() + 1;
            int strengthVal = spinnerStrength.getSelectedItemPosition() + 1;

            RoomNote roomNote = new RoomNote(pleasantnessVal, strengthVal);

            PipeTobacco tobacco = new PipeTobacco();
            tobacco.brand = brand;
            tobacco.blend = blend;
            tobacco.style = style;
            tobacco.flavoring = flavoring;
            tobacco.cut = cut;
            tobacco.roomNote = roomNote; // ✅ only store via RoomNote now
            tobacco.strains = strains;

            Executors.newSingleThreadExecutor().execute(() -> {
                db.pipeTobaccoDao().insert(tobacco);
                runOnUiThread(() -> {
                    Toast.makeText(this, "Pipe tobacco added!", Toast.LENGTH_SHORT).show();
                    finish(); // return to list
                });
            });
        });
    }
}
