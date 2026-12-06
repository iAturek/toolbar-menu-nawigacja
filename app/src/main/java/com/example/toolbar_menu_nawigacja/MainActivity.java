package com.example.toolbar_menu_nawigacja;

import androidx.appcompat.widget.Toolbar;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;

import android.view.MenuItem;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private RadioGroup rgSize;
    private CheckBox cbCheese, cbHam, cbMushrooms;
    private EditText etAddress;
    private Button btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Zamówienie pizzy");

        rgSize = findViewById(R.id.rgSize);
        cbCheese = findViewById(R.id.cbCheese);
        cbHam = findViewById(R.id.cbHam);
        cbMushrooms = findViewById(R.id.cbMushrooms);
        etAddress = findViewById(R.id.etAddress);
        btnNext = findViewById(R.id.btnNext);

        btnNext.setOnClickListener(v -> {
            int size = 0;
            String sizeName = "";

            int selectedSize = rgSize.getCheckedRadioButtonId();

            if (selectedSize == R.id.rbSmall) {
                size = 20;
                sizeName = "Mała";
            } else if (selectedSize == R.id.rbMedium) {
                size = 27;
                sizeName = "Średnia";
            } else if (selectedSize == R.id.rbLarge) {
                size = 34;
                sizeName = "Duża";
            }

            int extras = 0;
            String additions = "";

            if (cbCheese.isChecked()) {
                extras += 3;
                additions += "Ser, ";
            }

            if (cbHam.isChecked()) {
                extras += 3;
                additions += "Szynka, ";
            }

            if (cbMushrooms.isChecked()) {
                extras += 3;
                additions += "Pieczarki, ";
            }

            String address = etAddress.getText().toString();

            int total = size + extras;

            Intent intent = new Intent(MainActivity.this, SummaryActivity.class);
            intent.putExtra("sizeName", sizeName);
            intent.putExtra("additions", additions);
            intent.putExtra("address", address);
            intent.putExtra("total", total);

            startActivity(intent);
        });
    }

    @Override
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }


    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.action_about) {
            Intent intent = new Intent(MainActivity.this, AboutActivity.class);
            startActivity(intent);
            return true;

        } else if (id == R.id.action_clear) {
                rgSize.clearCheck();
                cbCheese.setChecked(false);
                cbHam.setChecked(false);
                cbMushrooms.setChecked(false);
                etAddress.setText("");

                Toast.makeText(this, "Formularz wyczyszczony", Toast.LENGTH_SHORT).show();
                return true;

            } else if (id == R.id.action_share) {
                Intent intent = new Intent(Intent.ACTION_SEND);
                intent.setType("text/plain");
                intent.putExtra(Intent.EXTRA_TEXT, "Zapraszam do zamówienia pizzy!");

                startActivity(Intent.createChooser(intent, "Udostępnij"));

                return true;
            }

            return super.onOptionsItemSelected(item);
        }

    }