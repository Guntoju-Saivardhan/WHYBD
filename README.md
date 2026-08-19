# WHYBD — daily Android app

This project packages the original mobile HTML experience as an Android WebView app and upgrades it for daily use.

## Included
- Original WHYBD UI and interactions
- Persistent app data using WebView local storage
- Native Android notification bridge
- Background reminder checker so scheduled reminders can fire when the app is not open
- Android 13+ notification permission request
- Portrait-first mobile experience
- Backup/restore already present in the original UI

## Open in Android Studio
1. Extract the ZIP.
2. Open the `WHYBD` folder in Android Studio.
3. Let Gradle sync.
4. Run on an Android phone or emulator.

## Important
The app is intentionally kept close to the supplied HTML rather than being redesigned. The next development pass can add a custom launcher icon, onboarding, daily goals, recurring reminders, calendar integration, and a native database if desired.


## Recent fixes
- Activity times display in 12-hour AM/PM format.
- Activity saving now rejects an end time earlier than the start time.
- Near midnight, the default 30-minute end time is capped at 11:59 PM instead of wrapping to the next day.

## Final daily-use pass
- 12-hour AM/PM clock throughout the visible UI
- Activity end time validation (cannot be before start)
- Home daily dashboard with progress, tasks, focus and next reminder
- Daily goals with completion and custom goals
- One-tap quick logging retained
- Evening review with mood and note, saved by date
- Secondary items remain under More to keep the main navigation calm
