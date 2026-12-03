package com.example.campusevents;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Receiver screen. Displays the extras sent by MainActivity and hands the venue
 * to a map app with an implicit Intent.
 *
 * Work through TODO 8 to TODO 11 in order.
 */
public class EventDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_event_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent intent = getIntent();
        String title = intent != null ? intent.getStringExtra(IntentKeys.TITLE) : null;
        int seats = intent != null ? intent.getIntExtra(IntentKeys.SEATS, -1) : -1;
        String venue = intent != null ? intent.getStringExtra(IntentKeys.VENUE) : null;

        TextView eventTitle = findViewById(R.id.eventTitle);
        TextView seatCount = findViewById(R.id.seatCount);
        TextView venueText = findViewById(R.id.venueText);

        eventTitle.setText((title == null || title.trim().isEmpty()) ? "Untitled event" : title);
        seatCount.setText(seats < 0 ? "Seats unavailable" : "Seats: " + seats);
        venueText.setText((venue == null || venue.trim().isEmpty()) ? "Venue unavailable" : venue);

        Button openMap = findViewById(R.id.openMap);
        boolean hasVenue = venue != null && !venue.trim().isEmpty();
        openMap.setEnabled(hasVenue);

        openMap.setOnClickListener(v -> {
            if (venue == null || venue.trim().isEmpty()) {
                return;
            }
            Uri location = Uri.parse("geo:0,0?q=" + Uri.encode(venue));
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, location);
            try {
                startActivity(mapIntent);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, "No map app available.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
