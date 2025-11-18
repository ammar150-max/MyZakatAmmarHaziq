package com.ammarhaziq.myzakat;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        // Enable the back button in the Action Bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Initialize and set the clickable URL TextView
        // Note: The 'android:autoLink="web"' attribute in the XML handles the clicking part.
        TextView websiteUrl = findViewById(R.id.textWebsiteUrl);
        websiteUrl.setText(R.string.github_url);

        // Set the other required details
        TextView developerDetails = findViewById(R.id.textDeveloperDetails);
        developerDetails.setText(R.string.developer_details);
    }

    /**
     * Handles the back button press on the action bar.
     * @param item The menu item selected (which will be the back arrow).
     * @return boolean
     */
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Check if the user clicked the home/up button (the back arrow)
        if (item.getItemId() == android.R.id.home) {
            finish(); // Close this activity and return to the previous one
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
