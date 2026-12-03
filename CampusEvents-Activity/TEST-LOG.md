# TODO 12 · Test Log and Reflection

Name: Rosemarie Ann P. Gailo  Section: COM242  Date: 12/3/2026

Device or emulator used (name and API level): Android Emulator (Pixel 8, API 36)
Does it have a map app? (yes / no / tested both): yes  

## Self-check result

LabSelfCheckTest: 8 / 8 passed.

## Manual tests

| # | Test | Input or change | Expected result | Actual result | Pass? |
|---|------|-----------------|-----------------|---------------|-------|
| 1 | Valid input | Campus Tech Expo, 40 | Details: Campus Tech Expo · Seats: 40 · National University Manila | Displays "Campus Tech Expo", "Seats: 40", and "National University Manila" | Yes |
| 2 | Zero seats | Campus Tech Expo, 0 | Seats: 0 | Displays "Seats: 0" | Yes |
| 3 | Blank title | (spaces), 40 | Error on title, stays on form | Error "Enter an event title" shown on title field, stays on form | Yes |
| 4 | Blank seats | Campus Tech Expo, (blank) | Error on seats, stays on form | Error "Enter a whole number of 0 or more" shown on seats field, stays on form | Yes |
| 5 | Too large | Campus Tech Expo, 2147483648 | Error on seats, stays on form | Error "Enter a whole number of 0 or more" shown on seats field, stays on form | Yes |
| 6 | Missing data | SEATS and VENUE putExtra lines commented out | Seats unavailable · Venue unavailable · map button disabled | Shows "Seats unavailable", "Venue unavailable", map button disabled | Yes |
| 7 | Map handoff | Tap Open venue in Maps | Map app opens, or "No map app available." and the screen stays open | Toast "No map app available." displayed and screen stays open | Yes |

Screenshots attached (file names): screenshot_main.png, screenshot_details.png
![](C:\Users\Rosemarie Gailo\Downloads\CTAPDEVL_COM242_Android-Intent-main\CTAPDEVL_COM242_Android-Intent-main\CampusEvents-Activity\screenshot_details.png)
![](C:\Users\Rosemarie Gailo\Downloads\CTAPDEVL_COM242_Android-Intent-main\CTAPDEVL_COM242_Android-Intent-main\CampusEvents-Activity\screenshot_main.png)

## Reflection (3–5 sentences)

Opening Event Details uses an explicit Intent because it specifies the exact class name (`EventDetailsActivity.class`) to navigate directly to an internal activity within the same application. In contrast, opening the venue uses an implicit Intent with `Intent.ACTION_VIEW` and a `geo:` URI because it declares an action and data instead of a specific target, allowing Android to launch any compatible external map app. The receiver distinguishes 0 seats from missing seat data by supplying a default value of `-1` in `getIntExtra(IntentKeys.SEATS, -1)`. If the extra is missing, it returns `-1` (triggering the fallback `"Seats unavailable"`), whereas passing zero explicitly returns `0` (which is displayed as `"Seats: 0"`).
