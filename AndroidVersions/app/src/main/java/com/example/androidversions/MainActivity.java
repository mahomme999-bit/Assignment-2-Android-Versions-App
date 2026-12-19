package com.example.androidversions;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private List<AndroidVersion> originalList;
    private List<AndroidVersion> displayList;
    private AndroidVersionAdapter adapter;
    private int sortMode = 0; // 0: Default, 1: A-Z, 2: Newest First
    private MaterialButton btnSort;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
        setContentView(R.layout.activity_main);

        originalList = new ArrayList<>();
        populateVersions();
        displayList = new ArrayList<>(originalList);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new AndroidVersionAdapter(displayList, item -> {
            String message = "You selected: " + item.getCodeName() + " (" + item.getVersion() + ")";
            Snackbar.make(recyclerView, message, Snackbar.LENGTH_SHORT).show();
        });
        recyclerView.setAdapter(adapter);

        btnSort = findViewById(R.id.btnSort);
        updateSortButtonText();

        btnSort.setOnClickListener(v -> {
            sortMode = (sortMode + 1) % 3;
            applySort();
            updateSortButtonText();
        });
    }

    private void populateVersions() {
        originalList.add(new AndroidVersion(R.drawable.ic_donut, "Donut", "1.6", 1));
        originalList.add(new AndroidVersion(R.drawable.ic_eclair, "Éclair", "2.0–2.1", 2));
        originalList.add(new AndroidVersion(R.drawable.ic_froyo, "Froyo", "2.2–2.2.3", 3));
        originalList.add(new AndroidVersion(R.drawable.ic_gingerbread, "Gingerbread", "2.3–2.3.7", 4));
        originalList.add(new AndroidVersion(R.drawable.ic_honeycomb, "Honeycomb", "3.0–3.2.6", 5));
        originalList.add(new AndroidVersion(R.drawable.ic_ics, "Ice Cream Sandwich", "4.0–4.0.4", 6));
        originalList.add(new AndroidVersion(R.drawable.ic_jellybean, "Jelly Bean", "4.1–4.3.1", 7));
        originalList.add(new AndroidVersion(R.drawable.ic_kitkat, "KitKat", "4.4–4.4.4", 8));
        originalList.add(new AndroidVersion(R.drawable.ic_lollipop, "Lollipop", "5.0–5.1.1", 9));
        originalList.add(new AndroidVersion(R.drawable.ic_marshmallow, "Marshmallow", "6.0–6.0.1", 10));
        originalList.add(new AndroidVersion(R.drawable.ic_nougat, "Nougat", "7.0–7.1.2", 11));
        originalList.add(new AndroidVersion(R.drawable.ic_oreo, "Oreo", "8.0–8.1", 12));
    }

    private void applySort() {
        displayList.clear();
        displayList.addAll(originalList);

        if (sortMode == 1) {
            displayList.sort(Comparator.comparing(AndroidVersion::getCodeName));
        } else if (sortMode == 2) {
            displayList.sort((v1, v2) -> Integer.compare(v2.getReleaseIndex(), v1.getReleaseIndex()));
        } else {
            displayList.sort(Comparator.comparingInt(AndroidVersion::getReleaseIndex));
        }
        adapter.notifyDataSetChanged();
    }

    private void updateSortButtonText() {
        if (sortMode == 0) {
            btnSort.setText("Default");
        } else if (sortMode == 1) {
            btnSort.setText("A–Z");
        } else {
            btnSort.setText("Newest");
        }
    }
}
