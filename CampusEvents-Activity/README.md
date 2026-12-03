# Campus Events · Android Intents Laboratory (Starter)

CTAPDEVL · Application Development and Emerging Technologies · Weeks 5–6
Android Studio · Java · XML Views · 90–120 minutes

You will finish a two-screen app. **MainActivity** reads an event title and seat count, then opens
**EventDetailsActivity** with an **explicit Intent** that carries three extras. EventDetailsActivity shows
the values and passes the venue to a map app with an **implicit Intent**.

The layouts are already built. Your work is the Intent code, marked `TODO 1` to `TODO 12`.

## Learning outcomes

| # | You will be able to… | TODOs | Course outcome |
|---|----------------------|-------|----------------|
| 1 | Register an Activity and open it with an explicit Intent | 1, 6, 7 | CO1 |
| 2 | Pass typed data with extras and read it back safely | 2–6, 8, 9 | CO1 |
| 3 | Hand a task to another app with an implicit Intent, and handle the case where no app can take it | 10, 11 | CO1 |
| 4 | Test valid, invalid, and missing data, and explain the results | 12 | CO1 |

## Setup (Part A)

1. Unzip the project. In Android Studio choose **File → Open** and select the `CampusEvents-Activity` folder.
2. Wait for **Gradle sync** to finish. If Android Studio offers to upgrade the Android Gradle Plugin, you may accept.
3. Start an emulator (API 24 or higher) and press **Run**.
4. **Checkpoint:** the Campus Events form appears. Tapping **View event details** shows the message
   "TODO: open Event Details". That message means the starter is working.

## Files you will edit

| File | TODOs |
|------|-------|
| `app/src/main/AndroidManifest.xml` | 1 |
| `app/src/main/java/com/example/campusevents/IntentKeys.java` | 2 |
| `app/src/main/java/com/example/campusevents/MainActivity.java` | 3–7 |
| `app/src/main/java/com/example/campusevents/EventDetailsActivity.java` | 8–11 |
| `TEST-LOG.md` | 12 |

**Do not rename** the view IDs, the classes, or `LabSelfCheckTest.java`.

## Part B · Check the layouts (no code)

Open `res/layout/activity_main.xml` and `activity_event_details.xml` in the **Code** view. Find these IDs.
Your Java code uses exactly these names.

| Screen | ID | View | Purpose |
|--------|----|------|---------|
| Main | `eventInput` | EditText | Event title |
| Main | `seatInput` | EditText (number) | Available seats |
| Main | `openDetails` | Button | View event details |
| Details | `eventTitle` | TextView | Received title |
| Details | `seatCount` | TextView | Received seats |
| Details | `venueText` | TextView | Received venue |
| Details | `openMap` | Button | Open venue in Maps |

## Part C · Explicit Intent and extras

| TODO | File | What to do | Checkpoint |
|------|------|-----------|------------|
| 1 | AndroidManifest.xml | Register `.EventDetailsActivity` with `android:exported="false"`. | — |
| 2 | IntentKeys.java | Add `TITLE`, `SEATS`, `VENUE` constants with the exact text shown in the file. | Code compiles. |
| 3 | MainActivity | Get `eventInput` and `seatInput` with `findViewById`. | — |
| 4 | MainActivity | Trim the title. If it is blank, call `setError("Enter an event title")` and `return`. | A blank title shows a red error. |
| 5 | MainActivity | Parse the seats with `Integer.parseInt`. Reject blank, negative, or too-large values with `setError("Enter a whole number of 0 or more")`. **0 is valid.** | Blank seats show an error. |
| 6 | MainActivity | `new Intent(this, EventDetailsActivity.class)` plus three `putExtra` calls: the title (String), the seats (**int**), and `VENUE_NAME` (String). | — |
| 7 | MainActivity | `startActivity(...)`, then delete the placeholder Toast. | Tapping the button opens a blank Event Details screen. |

## Part D · Receive the data and hand off to a map app

| TODO | What to do | Checkpoint |
|------|-----------|------------|
| 8 | Get the Intent with `getIntent()`. Read the title with `getStringExtra`, the seats with `getIntExtra(…, -1)`, and the venue with `getStringExtra`. | — |
| 9 | Show the values, with fallbacks: `Untitled event`, `Seats unavailable` (when seats is below 0), `Venue unavailable`. Show seats as `Seats: 40`. | Campus Tech Expo, Seats: 40, and National University Manila appear. |
| 10 | `openMap.setEnabled(...)` only when the venue is not null and not blank. | — |
| 11 | On click, build `Uri.parse("geo:0,0?q=" + Uri.encode(venue))` with `Intent.ACTION_VIEW`. Call `startActivity` inside `try`, and catch `ActivityNotFoundException` with the Toast "No map app available." | A map app opens, or the Toast appears and you stay on the screen. |

## Part E · Test (TODO 12)

### 1. Run the self-check

`app/src/androidTest/java/com/example/campusevents/LabSelfCheckTest.java` has 8 automatic tests. With an
emulator running, right-click the file and choose **Run 'LabSelfCheckTest'**.

All 8 tests fail in the starter. Each one turns green when the TODOs in its comment are done.

| Test | Checks | TODOs |
|------|--------|-------|
| t01 | A spaces-only title shows an error and stays on the form | 3, 4 |
| t02 | Blank seats show an error | 5 |
| t03 | 2147483648 seats show an error (too large for an int) | 5 |
| t04 | The explicit Intent names EventDetailsActivity and carries String/int/String extras | 1, 2, 6, 7 |
| t05 | The details screen shows all three values | 8, 9 |
| t06 | 0 seats shows `Seats: 0` | 5, 8, 9 |
| t07 | With no extras: all fallbacks show and the map button is disabled | 8, 9, 10 |
| t08 | The map button sends ACTION_VIEW with `geo:0,0?q=National%20University%20Manila` | 11 |

The self-check does not replace your own testing.

### 2. Test by hand and record the results in `TEST-LOG.md`

1. **Valid input:** Campus Tech Expo with 40 seats, then with 0 seats.
2. **Invalid input:** a blank or spaces-only title, blank seats, and 2147483648.
3. **Missing data:** temporarily comment out the SEATS and VENUE `putExtra` lines. Check that you see
   `Seats unavailable`, `Venue unavailable`, and a disabled map button. **Restore both lines afterwards.**
4. **Map handoff:** test on an emulator *with* Google Play/Maps, and on one *without*, if available.
   Record which environment you used.

Then write the 3–5 sentence reflection at the bottom of `TEST-LOG.md`.

## Troubleshooting

| Symptom | Check |
|---------|-------|
| App closes when you tap View event details | TODO 1. Is EventDetailsActivity registered in the manifest? |
| A value shows its fallback even though you sent it | Do the keys match on both sides? Use `IntentKeys` constants and never retype the text. |
| Seats show `Seats unavailable` for a valid number | Did you send the seats as an **int**? `putExtra(KEY, rawSeats)` sends a String. |
| `findViewById` returns null | Check the ID spelling, and confirm `setContentView` loads the correct layout first. |
| Map does nothing | Is the button enabled (TODO 10)? Is the listener attached (TODO 11)? Does the emulator have a map app? |

## Submit

- The project as a ZIP (**Build → Clean Project** first) or as a repository link, as your instructor directs.
- Labeled screenshots of both screens, plus the map app opening **or** the "No map app available." message.
- `TEST-LOG.md` with the test log and the reflection completed.

## Rubric (100 points)

| Criterion | Points |
|-----------|--------|
| Explicit navigation and screen setup: both screens run, and the button opens the correct Activity | 25 |
| Data transfer and validation: extras keep their types; valid, invalid, and missing data are handled | 35 |
| Implicit map handoff: the URI uses the received venue, and the app stays usable when no handler exists | 25 |
| Test evidence and reflection: screenshots and test log support the results; the reflection explains both Intent types | 15 |

References: [Intents and intent filters](https://developer.android.com/guide/components/intents-filters) ·
[Common intents](https://developer.android.com/guide/components/intents-common) ·
[Intent API](https://developer.android.com/reference/android/content/Intent)
