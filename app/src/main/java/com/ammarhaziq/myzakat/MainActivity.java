package com.ammarhaziq.myzakat;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    // Constants for Zakat Calculation
    private static final double NISAB_KEEP = 85.0;
    private static final double NISAB_WEAR = 200.0;
    private static final double ZAKAT_RATE = 0.025; // 2.5%

    // UI elements declaration
    private EditText goldWeightInput;
    private EditText goldValueInput;
    private RadioGroup goldTypeGroup;
    private TextView outputTotalValue;
    private TextView outputZakatPayableValue;
    private TextView outputTotalZakat;
    private TextView noticeMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Initialize UI elements by finding them by their IDs
        goldWeightInput = findViewById(R.id.goldWeightInput);
        goldValueInput = findViewById(R.id.goldValueInput);
        goldTypeGroup = findViewById(R.id.goldTypeGroup);
        Button calculateButton = findViewById(R.id.calculateButton);
        outputTotalValue = findViewById(R.id.outputTotalValue);
        outputZakatPayableValue = findViewById(R.id.outputZakatPayableValue);
        outputTotalZakat = findViewById(R.id.outputTotalZakat);
        noticeMessage = findViewById(R.id.noticeMessage);

        // 2. Set up the button click listener
        calculateButton.setOnClickListener(v -> calculateZakat());
    }

    // --- Action Bar Menu Setup ---

    // Inflate the menu XML file into the ActionBar
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    // Handle clicks on menu items (Share and About)
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_about) {
            // Navigate to the AboutActivity
            Intent intent = new Intent(this, AboutActivity.class);
            startActivity(intent);
            return true;
        } else if (id == R.id.action_share) {
            // Implement Share functionality
            shareAppUrl();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // --- Core Calculation Logic ---

    /**
     * Performs the Zakat calculation based on user input.
     */
    private void calculateZakat() {
        // Clear previous results and errors
        noticeMessage.setText("");

        String weightStr = goldWeightInput.getText().toString();
        String valueStr = goldValueInput.getText().toString();

        // Input Validation (Good Design Practice)
        if (weightStr.isEmpty() || valueStr.isEmpty()) {
            Toast.makeText(this, getString(R.string.toast_empty_fields), Toast.LENGTH_LONG).show();
            return;
        }

        double goldWeight;
        double goldValue;

        try {
            goldWeight = Double.parseDouble(weightStr);
            goldValue = Double.parseDouble(valueStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, getString(R.string.toast_invalid_number), Toast.LENGTH_LONG).show();
            return;
        }

        if (goldWeight <= 0 || goldValue <= 0) {
            Toast.makeText(this, getString(R.string.toast_positive_numbers), Toast.LENGTH_LONG).show();
            return;
        }

        // Determine Gold Type and Nisab (X)
        int selectedId = goldTypeGroup.getCheckedRadioButtonId();
        double nisab;
        String typeLabel;

        if (selectedId == R.id.radioKeep) {
            nisab = NISAB_KEEP;
            typeLabel = getString(R.string.keeping_85g);
        } else {
            nisab = NISAB_WEAR;
            typeLabel = getString(R.string.wearing_200g);
        }

        // 1. Calculate Total Value of Gold
        double totalValue = goldWeight * goldValue;

        // 2. Calculate Weight Subject to Zakat (Weight - X)
        double weightMinusNisab = goldWeight - nisab;
        double zakatWeight = Math.max(0.0, weightMinusNisab); // Use Math.max(0.0, ...) to ensure it's not negative

        // 3. Calculate Zakat Payable Value
        double zakatPayableValue = zakatWeight * goldValue;

        // 4. Calculate Total Zakat (2.5%)
        double totalZakat = zakatPayableValue * ZAKAT_RATE;

        // Format the output to two decimal places (RM)
        DecimalFormat decimalFormat = new DecimalFormat("RM #,##0.00");

        // Update Output TextViews
        outputTotalValue.setText(decimalFormat.format(totalValue));
        outputZakatPayableValue.setText(decimalFormat.format(zakatPayableValue));
        outputTotalZakat.setText(decimalFormat.format(totalZakat));

        // Set Helpful Notice (Good Design Practice)
        if (zakatWeight > 0) {
            noticeMessage.setText(getString(R.string.zakat_due_message, typeLabel, String.valueOf(nisab)));
        } else {
            noticeMessage.setText(getString(R.string.no_zakat_due_message, typeLabel, String.valueOf(nisab)));
        }
    }

    // --- Sharing Logic (Assignment Requirement) ---

    private void shareAppUrl() {
        String appUrl = getString(R.string.github_url);
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, getString(R.string.share_app_text, appUrl));

        // Use createChooser to ensure a list of sharing options appears
        startActivity(Intent.createChooser(shareIntent, getString(R.string.share_app_title)));
    }
}
