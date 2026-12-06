package com.example.toolbar_menu_nawigacja;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class SummaryActivity extends AppCompatActivity {

    private TextView tvSummary;
    private Button btnEdit, btnConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        tvSummary = findViewById(R.id.tvSummary);
        btnEdit = findViewById(R.id.btnEdit);
        btnConfirm = findViewById(R.id.btnConfirm);

        String sizeName = getIntent().getStringExtra("sizeName");
        String additions = getIntent().getStringExtra("additions");
        String address = getIntent().getStringExtra("address");
        int total = getIntent().getIntExtra("total", 0);

        getSupportActionBar().setTitle("Zamówienie: " + sizeName);

        if (additions == null || additions.isEmpty()) {
            additions = "Brak";
        }

        tvSummary.setText(
                "Rozmiar: " + sizeName +
                        "\nDodatki: " + additions +
                        "\nAdres: " + address +
                        "\n\nCena całkowita: " + total + " zł"
        );

        btnEdit.setOnClickListener(v -> finish());

        btnConfirm.setOnClickListener(v -> {
            Toast.makeText(this, "Zamówienie potwierdzone!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
