package com.example.campusevents;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Sender screen. Reads the event title and seat count, validates them,
 * and opens EventDetailsActivity with an explicit Intent.
 *
 * Work through TODO 3 to TODO 7 in order. Run the app after each one.
 */
public class MainActivity extends AppCompatActivity {

    /** Fixed venue for this lab. Send it as the third extra in TODO 6. */
    static final String VENUE_NAME = "National University Manila";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText eventInput = findViewById(R.id.eventInput);
        EditText seatInput = findViewById(R.id.seatInput);

        findViewById(R.id.openDetails).setOnClickListener(v -> {

            String title = eventInput.getText().toString().trim();
            if (title.isEmpty()) {
                eventInput.setError("Enter an event title");
                return;
            }

            String seatText = seatInput.getText().toString().trim();
            int seats;
            try {
                seats = Integer.parseInt(seatText);
            } catch (NumberFormatException e) {
                seatInput.setError("Enter a whole number of 0 or more");
                return;
            }
            if (seats < 0) {
                seatInput.setError("Enter a whole number of 0 or more");
                return;
            }

            Intent intent = new Intent(MainActivity.this, EventDetailsActivity.class);
            intent.putExtra(IntentKeys.TITLE, title);
            intent.putExtra(IntentKeys.SEATS, seats);
            intent.putExtra(IntentKeys.VENUE, VENUE_NAME);

           startActivity(intent);
        });
    }
}
