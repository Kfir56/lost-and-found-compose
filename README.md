# Lost & Found App

An Android app for reporting lost and found items on campus: a list, a new item form, item details and an edit screen.

Mobile Application Development (681180), Colman College. By: Kfir and Yuval <!-- TODO: full names -->

## How to run
1. Clone the repo into a folder whose path has only English letters:
   `git clone https://github.com/Kfir56/lost-and-found-compose.git`
2. Open the folder in the current stable Android Studio, with Android SDK 37 installed, and wait for the Gradle sync.
3. Choose an emulator or a phone with Android 13 (API 33) or newer.
4. Press **Run**.

From a terminal: `./gradlew assembleDebug` builds the app and `./gradlew test` runs the unit tests.

The items are kept in memory only, so closing the app resets the list to the sample items.

## Demo video
<!-- TODO: link to a 1-3 minute screen recording -->

## Submission
- A2: tag `a2`
