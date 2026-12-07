package com.example.toolbar_menu_nawigacja;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

public class MainActivity extends AppCompatActivity {

    private TextView tvCounter;
    private int counter = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        tvCounter = findViewById(R.id.tvCounter);

        updateCounter();
    }

    private void updateCounter() {
        tvCounter.setText(String.valueOf(counter));
        getSupportActionBar().setTitle("Licznik: " + counter);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.action_add) {
            counter++;
            updateCounter();
            return true;

        } else if (id == R.id.action_remove) {

            if (counter > 0) {
                counter--;
                updateCounter();
            } else {
                Toast.makeText(this, "Licznik nie może być mniejszy od zera", Toast.LENGTH_SHORT).show();
            }

            return true;
        } if (id == R.id.action_reset) {

            new AlertDialog.Builder(this)
                    .setTitle("Zerowanie licznika")
                    .setMessage("Czy na pewno chcesz wyzerować licznik?")
                    .setPositiveButton("Tak", (dialog, which) -> {
                        counter = 0;
                        updateCounter();
                    })
                    .setNegativeButton("Anuluj", null)
                    .show();

            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}