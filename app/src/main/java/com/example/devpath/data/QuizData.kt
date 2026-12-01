package com.example.devpath.data

import com.example.devpath.model.QuizQuestion

/** The 10 quiz questions. The quiz screen shows them in this order. */
object QuizData {

    val questions: List<QuizQuestion> = listOf(
        QuizQuestion(
            question = "What is a \"native\" mobile app?",
            options = listOf(
                "An app that only works offline",
                "An app built with the platform's own language and tools",
                "A website saved to the home screen",
                "An app that comes pre-installed on the phone",
            ),
            correctIndex = 1,
            explanation = "Native apps use the platform's own tools, e.g. Kotlin for Android or Swift for iOS.",
        ),
        QuizQuestion(
            question = "Which language does Google recommend for new Android apps?",
            options = listOf("Java", "Swift", "Kotlin", "C#"),
            correctIndex = 2,
            explanation = "Android has been \"Kotlin-first\" since 2019, and Jetpack Compose is written for Kotlin.",
        ),
        QuizQuestion(
            question = "Swift is the main language for building apps on…",
            options = listOf("Apple platforms", "Android", "Windows", "Smart TVs only"),
            correctIndex = 0,
            explanation = "Swift was created by Apple for iOS, iPadOS, macOS, watchOS and more.",
        ),
        QuizQuestion(
            question = "Flutter apps are written in which language?",
            options = listOf("JavaScript", "Dart", "Kotlin", "Python"),
            correctIndex = 1,
            explanation = "Flutter uses Dart, so one codebase can target Android, iOS and more.",
        ),
        QuizQuestion(
            question = "What is the main benefit of a cross-platform framework?",
            options = listOf(
                "Apps never have bugs",
                "No app store review is needed",
                "One codebase can ship to both Android and iOS",
                "Apps don't need an internet connection",
            ),
            correctIndex = 2,
            explanation = "Sharing one codebase saves time, though you still need some platform knowledge.",
        ),
        QuizQuestion(
            question = "Which Activity lifecycle method runs first when an Activity is created?",
            options = listOf("onStart()", "onResume()", "onCreate()", "onPause()"),
            correctIndex = 2,
            explanation = "onCreate() runs first. It's where this app calls setContent { } to show Compose UI.",
        ),
        QuizQuestion(
            question = "By default, what happens to an Activity when you rotate the screen?",
            options = listOf(
                "Nothing at all",
                "It is destroyed and re-created",
                "The app closes",
                "It is paused forever",
            ),
            correctIndex = 1,
            explanation = "Rotation is a configuration change. A ViewModel or rememberSaveable keeps your state safe.",
        ),
        QuizQuestion(
            question = "In Jetpack Compose, what is \"recomposition\"?",
            options = listOf(
                "Re-installing the app",
                "Re-running composables when the state they read changes",
                "Compiling the project again",
                "Restarting the emulator",
            ),
            correctIndex = 1,
            explanation = "When state changes, Compose re-runs only the composables that read that state.",
        ),
        QuizQuestion(
            question = "What does an Android Emulator let you do?",
            options = listOf(
                "Run and test your app on a virtual device on your computer",
                "Publish your app to Google Play",
                "Convert Kotlin code to Swift",
                "Design app icons",
            ),
            correctIndex = 0,
            explanation = "The emulator simulates a real device so you can test without a physical phone.",
        ),
        QuizQuestion(
            question = "Which type of test checks that tapping a button shows the right screen?",
            options = listOf("A UI test", "A load test", "A security audit", "A code formatter"),
            correctIndex = 0,
            explanation = "UI tests simulate taps and check what's on screen. This app has one for the welcome screen!",
        ),
    )
}
