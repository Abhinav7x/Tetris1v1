# Retro 1v1 Tetris for Android

A fully functional, retro-styled 1v1 Tetris game built with Kotlin and libGDX.

## Features
- Real-time 1v1 multiplayer via Firebase.
- Super Rotation System (SRS) and Guideline Tetris rules.
- Retro CRT scanline shader and pixel art aesthetic.
- In-app purchases for block skins via Dodo Payments.
- Node.js backend for matchmaking.

## Tech Stack
- **Game Engine:** libGDX 1.12.1
- **Language:** Kotlin 1.9.22
- **Backend:** Node.js (Express), Firebase Admin SDK
- **Database:** Firebase Realtime Database & Firestore
- **Payments:** Dodo Payments Android SDK

## Project Structure
- `android/`: Android-specific launcher and configuration.
- `core/`: Shared game logic, rendering, and network code.
- `backend/`: Node.js server for matchmaking and payment webhooks.
- `assets/`: Shared game assets (shaders, fonts, textures).

## Setup Instructions

### 1. Firebase Setup
- Create a project on the [Firebase Console](https://console.firebase.google.com/).
- Enable **Authentication** (Google & Anonymous).
- Enable **Realtime Database** and **Firestore**.
- Download `google-services.json` and place it in the `android/` directory.

### 2. Dodo Payments Setup
- Create a [Dodo Payments](https://dodopayments.com/) account.
- Copy your publishable key.
- Set your webhook URL to `https://<your-backend-url>/webhooks/dodo`.

### 3. Backend Deployment
- `cd backend`
- `npm install`
- Create a `.env` file based on `.env.example` and fill in your Firebase and Dodo keys.
- Deploy to Railway or any Node.js host.

### 4. Build the App
- Ensure you have JDK 17 and Android SDK installed.
- Run `./gradlew android:assembleDebug` to build the APK.

## License
MIT
