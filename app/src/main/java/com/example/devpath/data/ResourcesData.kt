package com.example.devpath.data

import com.example.devpath.model.LearningResource
import com.example.devpath.model.ResourceCategory

/** Free or low-cost learning resources, mostly official documentation and courses. */
object ResourcesData {

    val resources: List<LearningResource> = listOf(
        // Android
        LearningResource(
            title = "Android Basics with Compose",
            provider = "Google",
            description = "Free beginner course: build your first Android apps with Kotlin and Compose.",
            url = "https://developer.android.com/courses/android-basics-compose/course",
            category = ResourceCategory.Android,
        ),
        LearningResource(
            title = "Jetpack Compose tutorial",
            provider = "Android Developers",
            description = "A short, hands-on intro to building UI with composable functions.",
            url = "https://developer.android.com/develop/ui/compose/tutorial",
            category = ResourceCategory.Android,
        ),
        LearningResource(
            title = "Android codelabs",
            provider = "Google",
            description = "Guided, step-by-step coding exercises on many Android topics.",
            url = "https://developer.android.com/get-started/codelabs",
            category = ResourceCategory.Android,
        ),
        LearningResource(
            title = "Kotlin Koans",
            provider = "JetBrains",
            description = "Small exercises that teach Kotlin syntax, right in the browser.",
            url = "https://kotlinlang.org/docs/koans.html",
            category = ResourceCategory.Android,
        ),
        // iOS
        LearningResource(
            title = "SwiftUI tutorials",
            provider = "Apple",
            description = "Official step-by-step tutorials for building apps with SwiftUI.",
            url = "https://developer.apple.com/tutorials/swiftui",
            category = ResourceCategory.IOS,
        ),
        LearningResource(
            title = "The Swift Programming Language",
            provider = "Swift.org",
            description = "The official guide and documentation for the Swift language.",
            url = "https://www.swift.org/documentation/",
            category = ResourceCategory.IOS,
        ),
        LearningResource(
            title = "CS193p: Developing Apps for iOS",
            provider = "Stanford University",
            description = "Stanford's iOS course, with lectures free to watch online.",
            url = "https://cs193p.sites.stanford.edu/",
            category = ResourceCategory.IOS,
        ),
        LearningResource(
            title = "100 Days of SwiftUI",
            provider = "Hacking with Swift",
            description = "A free, structured daily course from zero to building apps.",
            url = "https://www.hackingwithswift.com/100/swiftui",
            category = ResourceCategory.IOS,
        ),
        // Flutter / cross-platform
        LearningResource(
            title = "Flutter documentation",
            provider = "Google",
            description = "Install Flutter, learn widgets and build your first cross-platform app.",
            url = "https://docs.flutter.dev/",
            category = ResourceCategory.Flutter,
        ),
        LearningResource(
            title = "Dart language tour",
            provider = "Dart.dev",
            description = "Everything you need to know about the Dart language, with examples.",
            url = "https://dart.dev/language",
            category = ResourceCategory.Flutter,
        ),
        LearningResource(
            title = "Kotlin Multiplatform",
            provider = "JetBrains",
            description = "Share Kotlin code between Android, iOS and more.",
            url = "https://www.jetbrains.com/kotlin-multiplatform/",
            category = ResourceCategory.Flutter,
        ),
        // Testing
        LearningResource(
            title = "Fundamentals of testing Android apps",
            provider = "Android Developers",
            description = "Why we test, what to test, and the different kinds of tests.",
            url = "https://developer.android.com/training/testing/fundamentals",
            category = ResourceCategory.Testing,
        ),
        LearningResource(
            title = "Testing your Compose layout",
            provider = "Android Developers",
            description = "Write UI tests that find, click and check composables.",
            url = "https://developer.android.com/develop/ui/compose/testing",
            category = ResourceCategory.Testing,
        ),
        LearningResource(
            title = "XCTest documentation",
            provider = "Apple",
            description = "Unit, performance and UI tests for apps on Apple platforms.",
            url = "https://developer.apple.com/documentation/xctest",
            category = ResourceCategory.Testing,
        ),
        LearningResource(
            title = "Appium documentation",
            provider = "Appium (OpenJS Foundation)",
            description = "Open-source automation for testing Android and iOS apps.",
            url = "https://appium.io/docs/en/latest/",
            category = ResourceCategory.Testing,
        ),
        // Design
        LearningResource(
            title = "Material Design 3",
            provider = "Google",
            description = "Google's design system: colour, type, components and guidelines.",
            url = "https://m3.material.io/",
            category = ResourceCategory.Design,
        ),
        LearningResource(
            title = "Human Interface Guidelines",
            provider = "Apple",
            description = "Apple's guidance for designing great apps on its platforms.",
            url = "https://developer.apple.com/design/human-interface-guidelines",
            category = ResourceCategory.Design,
        ),
        LearningResource(
            title = "Figma Help Center",
            provider = "Figma",
            description = "Learn the most popular UI design tool. Free plan and education plans available.",
            url = "https://help.figma.com/",
            category = ResourceCategory.Design,
            isFree = false,
        ),
        LearningResource(
            title = "Laws of UX",
            provider = "Jon Yablonski",
            description = "Short, visual explanations of the psychology behind good UX.",
            url = "https://lawsofux.com/",
            category = ResourceCategory.Design,
        ),
    )
}
