# Lost & Found App (A2)

Android app for Mobile Application Development (681180), Colman College. A3 and A4 will build on it.

Spec: @SPEC.md
The assignment brief is `docs/a2-llms.txt`. If it disagrees with the spec or with this file, the brief wins: tell us.
What is done, what is next and who does it: `docs/tasks.md`. Read it when a session starts, and tick a task in the pull request that finishes it.

## Commands
- Tests: `./gradlew test`
- Build: `./gradlew assembleDebug`
- Say what you did not run. Never write "it works" about something nobody ran.

## Stack
- Kotlin, Jetpack Compose, Material 3. One module: `app`.
- minSdk 33, compileSdk and targetSdk 37, as in the class project.
- Versions live only in `gradle/libs.versions.toml`.

## Conventions
- Each of the four screens is its own Activity, opened with an `Intent`. The class project uses one Activity; the A2 brief does not.
- An `Intent` carries the item's id, never the whole item. The screen looks the item up and handles the case where it is gone.
- The items live in one in-memory store that all the Activities share. Screens read a read-only `List` and change it only through the store's functions. The store never holds a `Context`.
- `Item` is a data class with `val` fields. Change an item with `copy`, never in place.
- The list is a `LazyColumn` with `key = { it.id }`.
- Screen composables are stateless: values in, events out. The Activity connects them to the store.
- Text typed in a form is kept in `rememberSaveable`.
- Colours, type and shapes come from `MaterialTheme`.
- Every text the user sees is in `res/values/strings.xml`, with Hebrew in `res/values-iw/strings.xml`. What the user typed is never translated.
- Use `start` and `end`, never `left` and `right`. Touch targets are at least 48 dp.
- Checking a form and changing the store are plain Kotlin, with unit tests.

## How we work with Claude
- Claude writes code with us. For each screen, propose a short plan first and wait for our OK.
- Build one screen or requirement at a time. Run the tests and the build before you say it is done.
- Change only what we asked for. At the end, list every file you changed and why.
- We review every change and must be able to explain every line. Keep the code simple, and explain anything we ask about.
- Never edit `REVIEW_LOG.md`. We write it ourselves.
- Name the spec number, such as 4.2, that a change is for.
- When something is unclear, ask. Do not guess.

## Must not
- XML layouts, Fragments, AppCompat or Material 2
- `!!`, `GlobalScope`, `runBlocking`
- New libraries or permissions without asking us
- Anything from A3 or A4: `NavHost`, `ViewModel`, dialogs, date and time pickers, Room, Firebase
- Committing `local.properties`, `google-services.json`, keystores or keys

## Gotchas
- Gradle does not start from a folder with Hebrew letters in its path. Clone into an English path.
