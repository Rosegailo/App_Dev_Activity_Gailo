package com.example.campusevents;

/**
 * Shared extra keys. The sender (MainActivity) and the receiver (EventDetailsActivity)
 * both use these constants, so a typo in one place cannot break the hand-off.
 */
public final class IntentKeys {
    private IntentKeys() {}

    public static final String TITLE = "campus.event.TITLE";
    public static final String SEATS = "campus.event.SEATS";
    public static final String VENUE = "campus.event.VENUE";

    // TODO 2 (Part C · lab slide 9): declare three public static final String constants.
    //   TITLE  → "campus.event.TITLE"
    //   SEATS  → "campus.event.SEATS"
    //   VENUE  → "campus.event.VENUE"
    // Copy the text exactly. The self-check tests send and expect these exact keys.

}
