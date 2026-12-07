package com.example.toolbar_menu_nawigacja;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.CompoundButton;

import androidx.appcompat.app.AlertDialog;

public class MainActivity extends AppCompatActivity {

    private RadioGroup rgSize;
    private CheckBox cbCheese, cbHam, cbMushrooms;
    private EditText etAddress;
    private Button btnNext;

    private View orderContent;
    private View settingsContent;

    private Switch switchNotifications;
    private Switch switchDarkMode;
    private Switch switchSound;
    private Switch switchAutoSave;

    private TextView tvSettingsSummary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle(R.string.title_order);

        rgSize = findViewById(R.id.rgSize);
        cbCheese = findViewById(R.id.cbCheese);
        cbHam = findViewById(R.id.cbHam);
        cbMushrooms = findViewById(R.id.cbMushrooms);
        etAddress = findViewById(R.id.etAddress);
        btnNext = findViewById(R.id.btnNext);

        orderContent = findViewById(R.id.orderContent);
        settingsContent = findViewById(R.id.settingsContent);

        switchNotifications = findViewById(R.id.switchNotifications);
        switchDarkMode = findViewById(R.id.switchDarkMode);
        switchSound = findViewById(R.id.switchSound);
        switchAutoSave = findViewById(R.id.switchAutoSave);

        tvSettingsSummary = findViewById(R.id.tvSettingsSummary);

        CompoundButton.OnCheckedChangeListener settingsListener =
                (button, isChecked) -> updateSettingsSummary();

        switchNotifications.setOnCheckedChangeListener(settingsListener);
        switchDarkMode.setOnCheckedChangeListener(settingsListener);
        switchSound.setOnCheckedChangeListener(settingsListener);
        switchAutoSave.setOnCheckedChangeListener(settingsListener);

        updateSettingsSummary();

        BottomNavigationView bottomNavigation =
                findViewById(R.id.bottomNavigation);

        bottomNavigation.setOnItemSelectedListener(item -> {

            if (item.getItemId() == R.id.nav_order) {
                orderContent.setVisibility(View.VISIBLE);
                settingsContent.setVisibility(View.GONE);
                getSupportActionBar().setTitle(R.string.title_order);
                return true;

            } else if (item.getItemId() == R.id.nav_settings) {
                orderContent.setVisibility(View.GONE);
                settingsContent.setVisibility(View.VISIBLE);
                getSupportActionBar().setTitle(R.string.title_settings);
                return true;
            }

            return false;
        });

        btnNext.setOnClickListener(v -> {
            int size = 0;
            String sizeName = "";

            int selectedSize = rgSize.getCheckedRadioButtonId();

            if (selectedSize == R.id.rbSmall) {
                size = 20;
                sizeName = getString(R.string.size_small);
            } else if (selectedSize == R.id.rbMedium) {
                size = 27;
                sizeName = getString(R.string.size_medium);
            } else if (selectedSize == R.id.rbLarge) {
                size = 34;
                sizeName = getString(R.string.size_large);
            }

            int extras = 0;
            String additions = "";

            if (cbCheese.isChecked()) {
                extras += 3;
                additions += getString(R.string.addition_cheese);
            }

            if (cbHam.isChecked()) {
                extras += 3;
                additions += getString(R.string.addition_ham);
            }

            if (cbMushrooms.isChecked()) {
                extras += 3;
                additions += getString(R.string.addition_mushrooms);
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

    private void updateSettingsSummary() {

        String enabled = "";

        if (switchNotifications.isChecked()) {
            enabled += getString(R.string.setting_notifications) + ", ";
        }

        if (switchDarkMode.isChecked()) {
            enabled += getString(R.string.setting_dark) + ", ";
        }

        if (switchSound.isChecked()) {
            enabled += getString(R.string.setting_sound) + ", ";
        }

        if (switchAutoSave.isChecked()) {
            enabled += getString(R.string.setting_auto_save) + ", ";
        }

        if (enabled.isEmpty()) {
            tvSettingsSummary.setText(R.string.settings_enabled_none);
        } else {
            enabled = enabled.substring(0, enabled.length() - 2);

            tvSettingsSummary.setText(
                    getString(R.string.settings_enabled_prefix) + " " + enabled
            );
        }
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

            Toast.makeText(this, R.string.form_cleared, Toast.LENGTH_SHORT).show();
            return true;

        } else if (id == R.id.action_share) {
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_TEXT, getString(R.string.share_message));

            startActivity(Intent.createChooser(intent, getString(R.string.share_title)));
            return true;
        } else if (id == R.id.action_reset) {

            new AlertDialog.Builder(this)
                    .setTitle(R.string.reset_title)
                    .setMessage(R.string.reset_message)
                    .setPositiveButton(R.string.reset_yes, (dialog, which) -> {

                        switchNotifications.setChecked(false);
                        switchDarkMode.setChecked(false);
                        switchSound.setChecked(false);
                        switchAutoSave.setChecked(false);

                        updateSettingsSummary();

                        Toast.makeText(
                                this,
                                R.string.reset_done,
                                Toast.LENGTH_SHORT
                        ).show();

                    })
                    .setNegativeButton(R.string.reset_no, null)
                    .show();

            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
