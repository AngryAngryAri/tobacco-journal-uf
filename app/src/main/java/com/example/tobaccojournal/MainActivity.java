package com.example.tobaccojournal;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import java.util.List;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import android.content.Intent;
import android.widget.Button;


public class MainActivity extends AppCompatActivity {

    private RecyclerView cigarRecyclerView;
    private CigarAdapter cigarAdapter;
    private CigarDatabase db;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cigarRecyclerView = findViewById(R.id.cigarRecyclerView);
        cigarRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        cigarAdapter = new CigarAdapter(new ArrayList<>());
        cigarRecyclerView.setAdapter(cigarAdapter);

        db = CigarDatabase.getDatabase(this);

        // 🔹 Set up the PipeTobacco button right away
        Button buttonPipeTobacco = findViewById(R.id.buttonPipeTobacco);
        buttonPipeTobacco.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, PipeTobaccoActivity.class);
            startActivity(intent);
        });

        // 🔹 Background DB work for cigars
        Executors.newSingleThreadExecutor().execute(() -> {
            if (db.cigarDao().getAllCigars().isEmpty()) {
                Cigar testCigar1 = new Cigar();
                testCigar1.brand = "Arturo Fuente";
                testCigar1.name = "Hemingway Short Story";
                testCigar1.rating = 9;

                Cigar testCigar2 = new Cigar();
                testCigar2.brand = "Liga Privada";
                testCigar2.name = "No. 9 Robusto";
                testCigar2.rating = 10;

                db.cigarDao().insert(testCigar1);
                db.cigarDao().insert(testCigar2);
            }

            List<Cigar> cigars = db.cigarDao().getAllCigars();
            runOnUiThread(() -> cigarAdapter.updateList(cigars));
        });
    }}
