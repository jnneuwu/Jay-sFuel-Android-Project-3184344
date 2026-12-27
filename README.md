# Jay's Fuel

Android app for the Mobile Development module, Griffith College Dublin (December 2025).
Author: Mingyu Yang (3184344).

Jay's Fuel is a loyalty app for a petrol station. The user collects points, redeems them
for rewards, and shows a QR code to use a reward in the shop.

## Screenshots

| Home | Home at night | Rewards | Coupon | Profile |
|---|---|---|---|---|
| ![Home](docs/screenshots/home.png) | ![Home, night mode](docs/screenshots/home_night.png) | ![Rewards](docs/screenshots/rewards.png) | ![Coupon QR code](docs/screenshots/coupon_qr.png) | ![Profile](docs/screenshots/profile.png) |

These images were rendered from this code by an automated test in a simulated Android 15
(Robolectric) with sample light-sensor values. They are not photos of a phone.

## Features

- **Home:** fuel price chart and current prices (sample data), a button that opens nearby
  petrol stations in a map app, and a button that opens the scan demo.
- **Light and dark theme:** below 10 lux the app switches to night mode. After the user presses
  "Toggle theme", the sensor no longer changes the theme.
- **Rewards:** seven rewards that can be redeemed with points. "Refill Points" adds 1,200
  points to simulate buying fuel.
- **Coupons:** each redeemed reward gets a QR code. Coupons are read from the local
  database, so they are still there after a restart.
- **Profile:** name, car, birthday and one of five avatars, plus the reward history and the
  points history with dates.

## Tech stack

| Area | Used |
|---|---|
| Language | Kotlin 2.2.21 |
| UI | Jetpack Compose, Material 3, Navigation Compose |
| Storage | Room (reward and points history), SharedPreferences (profile and point balance) |
| Chart | MPAndroidChart 3.1.0 |
| QR code | ZXing core 3.4.1 (creates codes only) |
| Build | Gradle 8.13, Android Gradle plugin 8.13.0, Java 17 |

The app supports Android 7.0 (API 24) and newer, and targets API 36.

## How to run

1. Install Android Studio Narwhal 3 Feature Drop (2025.1.3) or newer.
2. Clone this repository and open its top folder in Android Studio.
3. Wait for the Gradle sync. If asked, install Android SDK 36.
4. Select an emulator or a phone and press **Run**.

From the command line (`gradlew.bat` on Windows):

```
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

The unit tests check that redeeming takes the right number of points, fails when there are too
few, that a refill is added to the balance, and that a saved record finds its reward again.

## Project layout

```
app/src/main/java/com/example/jaysfuel/
  MainActivity.kt      light sensor, theme, opening the map
  ScanQRActivity.kt    scan screen (UI demo)
  model/               UserManager, Room database, SharedPreferences, reward list
  ui/                  Compose screens: home, rewards, coupon, profile, scan, theme
app/src/test/          unit tests
```

## Known limitations

- **The scan screen is a UI demo.** It does not use the camera and does not read any code.
- **Fuel prices are fixed sample data.** The app does not download real prices.
- **Points are simulated.** They come from the "Refill Points" button, not from real purchases.
- **Coupons are not verified.** The QR code holds plain text (reward id, name and cost). It is
  the same for every coupon of the same reward, and a used coupon cannot be marked as used.
- **There is no account or server.** All data stays on the phone.
- **The theme choice is not saved.** After the app is closed, the light sensor decides again.

## Image credits

The avatar images are third-party artwork from a website recommended by the module lecturer.
