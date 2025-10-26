package com.example.tobaccojournal;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

public class PipeTobaccoActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private PipeTobaccoAdapter adapter;
    private PipeTobaccoDao pipeTobaccoDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pipe_tobacco);

        recyclerView = findViewById(R.id.recyclerViewPipeTobacco);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Safer to init with empty list instead of null
        adapter = new PipeTobaccoAdapter(this, new ArrayList<>());
        recyclerView.setAdapter(adapter);

        // Get DAO from Room database
        CigarDatabase db = CigarDatabase.getDatabase(this);
        pipeTobaccoDao = db.pipeTobaccoDao();

        // Button → AddPipeTobaccoActivity
        Button buttonAdd = findViewById(R.id.buttonAddTobacco);
        buttonAdd.setOnClickListener(v -> {
            Intent intent = new Intent(PipeTobaccoActivity.this, AddPipeTobaccoActivity.class);
            startActivity(intent);
        });

        // Initial load
        loadPipeTobaccos();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Reload list when returning from Add screen
        loadPipeTobaccos();
    }

    private void loadPipeTobaccos() {
        Executors.newSingleThreadExecutor().execute(() -> {
            List<PipeTobacco> tobaccos = pipeTobaccoDao.getAllTobaccos();
            runOnUiThread(() -> adapter.setPipeTobaccoList(tobaccos));
        });
    }
}
