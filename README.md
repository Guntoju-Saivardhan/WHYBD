# WHYBD — Daily Productivity & Reminder App

WHYBD is a lightweight Android app that packages a daily productivity dashboard and time-tracking experience into a native Android WebView container. It blends web-based task management with native background reminders and notifications.

## Features

* **Daily Dashboard:** View progress, active tasks, current focus, and upcoming reminders at a glance.
* **Background Reminders:** Includes a native Android notification bridge and background checker so alerts fire even when the app is closed.
* **Smart Time Tracking:** Features 12-hour AM/PM formatting and input validation (prevents invalid end times and midnight clock overlaps).
* **Evening Review & Daily Goals:** Track custom goals, record end-of-day notes, and log mood entries by date.
* **Data Backup:** Supports local data persistence along with full backup and restore options.
* **Android 13+ Ready:** Pre-configured with native runtime notification permission handling.

## Tech Stack

* **Language:** Java (Android Native)
* **UI/Frontend:** Embedded HTML, CSS, JavaScript (WebView)
* **Build Tool:** Gradle

## Getting Started

1. Clone or download this repository.
2. Open **Android Studio** and select **Open**, then choose the `WHYBD` directory.
3. Allow Gradle to sync dependencies.
4. Run the project on an Android emulator or physical device.

## Roadmap

* Add custom launcher icons and a guided onboarding flow.
* Integrate recurring reminders and system calendar sync.
* Migrate web local storage to a native SQLite/Room database.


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
