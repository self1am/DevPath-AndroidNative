# DevPath

**Your path into mobile dev.** DevPath is a small Android app for university students who want to become mobile app developers. It covers career roles, step-by-step learning roadmaps, free learning resources and a 10-question quiz.

It is built with Kotlin, Jetpack Compose and Material 3, and runs fully offline: there's no backend, no accounts and no API keys.

| | |
|---|---|
| Language / UI | Kotlin, Jetpack Compose, Material 3 |
| Build | Gradle (Kotlin DSL) with a version catalog (`gradle/libs.versions.toml`), AGP 9.5 |
| SDK | minSdk 26, compile/target SDK 37 |
| Libraries | Compose BOM, Navigation Compose, DataStore Preferences, AndroidX core/activity/lifecycle |

---

## 1. Open and run it in Android Studio (Windows)

1. Install the latest stable **Android Studio** from <https://developer.android.com/studio>. Accept the default components, including the Android SDK.
2. Start Android Studio and choose **File ▸ Open** (or **Open** on the welcome screen).
3. Select the **`AndDevPath`** folder (the one that contains `settings.gradle.kts`) and click **OK**.
4. Wait for **Gradle sync** to finish (progress bar at the bottom right). The first sync downloads Gradle and the libraries, so it can take a few minutes. Do this before the session, on a good connection.
   - If Android Studio offers to install a missing SDK platform (API 37), click the link to install it.
5. Pick an emulator in the device drop-down in the toolbar (see section 2 if there isn't one).
6. Press the green **Run ▶** button (or `Shift+F10`). The app opens on the welcome screen.

**Compose previews:** open any file in `ui/screens/`, then click **Split** or **Design** at the top right of the editor. Every screen has a `@Preview`.

**Run the UI test:** start an emulator, open `app/src/androidTest/java/com/example/devpath/WelcomeScreenTest.kt`, and click the green ▶ next to the class name.

**From the command line** (in Android Studio's Terminal tab):

```bat
gradlew.bat assembleDebug
gradlew.bat lint
gradlew.bat connectedDebugAndroidTest
```

The last command needs a running emulator.

## 2. Create an emulator

1. In Android Studio, open **Tools ▸ Device Manager**.
2. Click **+** ▸ **Create Virtual Device**.
3. Choose a phone, e.g. **Pixel 8**, and click **Next**.
4. Choose a recent system image (API 35 or newer, with the "Google APIs" label). Click the download icon next to it if needed, then **Next**.
5. Click **Finish**, then press ▶ next to the new device to start it.

Tips for the projector:
- Start the emulator **before** the session. A cold boot can take a minute.
- In the emulator's side toolbar, the two **rotate** buttons rotate the device. You'll need them for demo step 4.
- To show dark mode, open the emulator's **Settings ▸ Display ▸ Dark theme**.

---

## 3. Live demo cheat sheet

All paths start at `app/src/main/java/com/example/devpath/`.
After each code change, press **Run ▶** again, or use **Apply Changes** (`Ctrl+F10`) to update the running app without restarting it.

### 1. Restyle the whole app with one colour

**File:** `ui/theme/Color.kt`, **line 10**

```kotlin
val BrandPrimary = Color(0xFF3F51B5)
```

Change the hex value, e.g. `Color(0xFF00897B)` (teal), `Color(0xFFE91E63)` (pink) or `Color(0xFFFF6F00)` (orange), then run again. Buttons, cards, progress bars, the score ring and the dark theme all update, because `ui/theme/Theme.kt` derives the whole light and dark colour scheme from this one value. Dynamic (wallpaper) colour is turned off, so your colour always wins.

> Tip: the colour square in the editor gutter next to line 10 opens a colour picker.

### 2. Edit the dashboard greeting

**File:** `ui/screens/HomeScreen.kt`, **line 69** (look for the `✏️ LIVE DEMO` comment)

```kotlin
text = "Hi, future developer 👋",
```

Change the text, e.g. `"Welcome, CS class of 2029! 🎓"`. With the **Split** view open, the `HomeScreenPreview` (light and dark) updates as you type. In the running app, use **Apply Changes**.

### 3. Add a new career role

**File:** `data/RolesData.kt`. Paste a new block **after the last role** (the UI/UX Designer block ends on **line 175** with `),`; paste before the `)` on line 176):

```kotlin
        Role(
            id = "games",
            title = "Mobile Game Developer",
            icon = Icons.Rounded.Devices,
            summary = "Builds fun, fast games for phones and tablets.",
            keyTech = listOf("Unity", "C#", "Godot", "Kotlin"),
            whatTheyDo = "Mobile game developers design gameplay, program game logic and make games run smoothly on phones.",
            coreSkills = listOf("Programming in C# or Kotlin", "Game loops and physics", "Performance tuning"),
            roadmap = listOf(
                RoadmapStep("Learn a language", "C# for Unity, or GDScript for Godot."),
                RoadmapStep("Build a tiny game", "A clone of a classic arcade game."),
                RoadmapStep("Ship it", "Publish to Google Play and share it with friends."),
            ),
            projectIdeas = listOf("A one-button endless runner", "A puzzle game with 10 levels"),
        ),
```

Run again. The new role appears on the **Careers** screen with its own detail page and roadmap, and the dashboard shows "x / 6" roles explored. No UI code changes. That's the point of keeping the data separate from the UI.

(`Icons.Rounded.Devices` is already imported. To use another icon, e.g. `Icons.Rounded.SportsEsports`, type it and press `Alt+Enter` to add the import.)

### 4. Rotate mid-quiz: state survives a lifecycle change

1. Open the **Quiz** tab and answer 3 or 4 questions.
2. Rotate the emulator with the rotate button in the emulator side toolbar, or `Ctrl+←` / `Ctrl+→`.
3. The quiz is still on the same question, with the same score and the same selected answer.

**What to explain:** rotation is a *configuration change*. Android destroys `MainActivity` and creates a new one (the manifest deliberately does **not** set `android:configChanges`). Any state held with plain `remember` would be lost. The quiz state lives in `ui/screens/QuizViewModel.kt` (`class QuizViewModel`, line 18), and a `ViewModel` survives the Activity being recreated.

For comparison, the **Resources** screen's selected filter chip uses `rememberSaveable` (`ui/screens/ResourcesScreen.kt`, line 61), which also survives rotation. Pick "iOS", rotate, and it stays selected.

---

## Project structure

```
app/src/main/java/com/example/devpath/
├── MainActivity.kt          Single activity: theme, Scaffold, bottom bar, NavHost (all 7 routes)
├── model/Models.kt          Data classes: Role, RoadmapStep, LearningResource, QuizQuestion
├── data/
│   ├── RolesData.kt         The 5 career roles (plain Kotlin list)
│   ├── ResourcesData.kt     Learning resources with official URLs
│   ├── QuizData.kt          The 10 quiz questions
│   └── ScorePreferences.kt  DataStore: best quiz score + roles explored
└── ui/
    ├── theme/               Color.kt (BrandPrimary), Theme.kt (scheme from one colour), Type.kt
    ├── components/          Shared composables: RoleCard, TechChip, IconBadge, bottom bar, shared elements
    └── screens/             One file per screen + QuizViewModel
        ├── WelcomeScreen.kt      1. Welcome / onboarding
        ├── HomeScreen.kt         2. Dashboard
        ├── CareersScreen.kt      3. Careers list
        ├── RoleDetailScreen.kt   4. Role detail (shared element transition from the list)
        ├── ResourcesScreen.kt    5. Filterable resources (opens links with ACTION_VIEW)
        ├── QuizScreen.kt         6. Quiz
        └── QuizResultScreen.kt   7. Result with animated score ring
```

## Compose concepts to point out

| Concept | Where to show it |
|---|---|
| Composable functions | Any `@Composable fun` in `ui/screens/` |
| State and recomposition | `selectedCategory` in `ResourcesScreen.kt`: tap a chip and the list re-filters |
| `remember` / `rememberSaveable` | `WelcomeScreen.kt` (`remember`), `ResourcesScreen.kt` (`rememberSaveable`) |
| ViewModel and lifecycle | `QuizViewModel.kt` + demo step 4 |
| Stateless vs stateful | `QuizScreen` (gets state from the ViewModel) vs `QuizContent` (just draws it) |
| Navigation | `NavHost` and `Routes` in `MainActivity.kt` |
| Animations | `animateFloatAsState` (dashboard bars), `AnimatedVisibility` (quiz feedback), `AnimatedContent` (question change), shared elements (Careers → detail) |
| Persistence | `ScorePreferences.kt` (DataStore): finish a quiz and the best score appears on Home |
| Previews | The `@Preview` at the bottom of every screen file |
| UI testing | `app/src/androidTest/.../WelcomeScreenTest.kt` |
