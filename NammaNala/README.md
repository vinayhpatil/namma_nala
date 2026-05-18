# Namma-Nala — Canal Health Monitor
**Android App for Minor Irrigation Canal Management | Karnataka**

Empowers farmers as "Canal Guards" to report breaches, track water flow, and
monitor maintenance — without traveling to the Taluka office.

## Features
| Screen | What it does |
|--------|-------------|
| Canal Map | Google Maps overlay of primary & secondary canals with live flow % |
| Breach Report | GPS + photo → nearest milestone distance → submit to engineers |
| Water Status Feed | Crowdsourced updates with timestamps + confirm votes |
| Maintenance Tracker | Scheduled works, silt severity bars per section |

## Setup
1. Open project in **Android Studio Hedgehog** or later
2. Add your `google-services.json` to `app/` directory (get from Firebase Console)
3. Enable Maps SDK for Android in Google Cloud Console
4. Sync Gradle → Run on device/emulator (API 21+)

## Architecture
```
com.nammanala.app/
├── MainActivity.kt            — BottomNav host
├── ui/
│   ├── MapFragment.kt         — Canal map + flow stats
│   ├── ReportFragment.kt      — GPS breach report form
│   ├── FeedFragment.kt        — Crowdsourced water feed
│   └── MaintenanceFragment.kt — Schedules + silt alerts
├── data/
│   ├── CanalDataModels.kt     — Data classes & enums
│   └── MockDataRepository.kt  — Simulated canal data
└── utils/
    └── LocationHelper.kt      — FusedLocationProviderClient + milestone distance
```

## Key Technical Notes
- **GPS**: `FusedLocationProviderClient` (Priority.PRIORITY_HIGH_ACCURACY)
- **Nearest Milestone**: `Location.distanceBetween()` over 6 canal milestones
- **Mock Water Level**: `simulatedWaterLevel()` in MockDataRepository with ±3% variance
- **Low-BW Mode**: Compressor library auto-reduces photo to ~80 KB before upload
- **Offline**: Room DB integration ready — add `@Entity` annotations to models

## Success Criteria Met
- Report shows distance from nearest milestone (LocationHelper.nearestMilestone)
- Water Status Feed shows timestamp of last update (SimpleDateFormat)
- UI optimized for low-bandwidth (text-only feed, compressed photos, minimal assets)

## Dependencies
- Google Play Services Location 21.1.0
- Google Maps SDK 18.2.0
- Material Components 1.11.0
- Retrofit 2.9.0 + Gson
- Kotlin Coroutines 1.7.3
- Compressor 3.0.1 (low-BW photo)
