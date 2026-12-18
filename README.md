# Mobile_APP — Android Intent Class Work

An Android (Java) sample application demonstrating **Explicit** and **Implicit Intents** across four class work exercises using `MainActivity` (Screen 1) and `SecondActivity` (Screen 2).

## Project Structure

- `app/src/main/AndroidManifest.xml` — Registers `MainActivity` (launcher activity) and `SecondActivity`.
- `app/src/main/java/com/example/mobile_app/MainActivity.java` — Screen 1 logic handling all 4 Intent actions and receiving results from Screen 2.
- `app/src/main/java/com/example/mobile_app/SecondActivity.java` — Screen 2 logic displaying incoming extras and returning result data to Screen 1.
- `app/src/main/res/layout/activity_main.xml` — Screen 1 UI (`etInput`, 4 action buttons, and `tvReturnResult`).
- `app/src/main/res/layout/activity_second.xml` — Screen 2 UI (`tvResult`, `etReturnData`, and `btnSendBack`).

---

## Class Work Exercises Explained

### 1. Explicit Intent (No Data): Screen 1 → Screen 2
Opens `SecondActivity` from `MainActivity` without passing any extra data.
- **Trigger:** Button `1. Go to SecondActivity (No Data)` (`btnNoData`)
- **How it works:**
  - `MainActivity` creates `new Intent(MainActivity.this, SecondActivity.class)` and calls `startActivity(intent)`.
  - Because no `"USER_NAME"` extra is present, `SecondActivity` displays `"SecondActivity (មិនមាន Data បោះមកទេ)"` in `tvResult`.

### 2. Explicit Intent (Send Data): Screen 1 → Screen 2
Sends text entered on Screen 1 to Screen 2 and displays it there.
- **Trigger:** Button `2. Go to SecondActivity (Send Data)` (`btnSendData`)
- **How it works:**
  - `MainActivity` reads the text from `etInput`, attaches it via `intent.putExtra("USER_NAME", name)`, and calls `startActivity(intent)`.
  - `SecondActivity` checks `intent.hasExtra("USER_NAME")`, reads it with `intent.getStringExtra("USER_NAME")`, and shows `"សូមស្វាគមន៍៖ " + receivedName` in `tvResult`.

### 3. Intent Returning Data: Screen 2 → Screen 1
Launches Screen 2 for a result, lets the user enter text on Screen 2, and sends that data back to Screen 1.
- **Trigger:**
  - Screen 1: Button `3. Go to SecondActivity (Get Data Back)` (`btnGetResult`)
  - Screen 2: Button `Send Data Back to Screen 1` (`btnSendBack`)
- **How it works:**
  - `MainActivity` registers an `ActivityResultLauncher<Intent>` using `registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), ...)` and starts `SecondActivity` with `resultLauncher.launch(intent)`.
  - On Screen 2, clicking `btnSendBack` reads `etReturnData`, stores it in a new `Intent` under key `"RETURN_DATA"`, calls `setResult(RESULT_OK, returnIntent)`, and closes `SecondActivity` with `finish()`.
  - Back in `MainActivity`, when `result.getResultCode() == RESULT_OK && result.getData() != null`, it reads `"RETURN_DATA"` and updates `tvReturnResult`.

### 4. Implicit Intent (Open Webpage): Screen 1 → Browser
Opens a webpage directly from Screen 1 using `Intent.ACTION_VIEW`.
- **Trigger:** Button `4. Open Website (Implicit Intent)` (`btnOpenWeb`)
- **How it works:**
  - `MainActivity` reads `etInput`:
    - If empty, it opens `https://elearning.aeu.cloud`.
    - If non-empty, it opens `https://www.google.com/search?q=<encoded_query>`.
  - It creates `new Intent(Intent.ACTION_VIEW, Uri.parse(url))` and calls `startActivity(webIntent)` so Android opens the URL in a browser.

---

## Requirements & Build

- **Language:** Java (Java 11)
- **Min SDK:** 24 | **Compile / Target SDK:** 37
- Open the project in **Android Studio** and click **Run** (or run `./gradlew assembleDebug` from the project root).
