package com.example.devpath.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Android
import androidx.compose.material.icons.rounded.BugReport
import androidx.compose.material.icons.rounded.Devices
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.PhoneIphone
import com.example.devpath.model.RoadmapStep
import com.example.devpath.model.Role

/**
 * All the career roles shown in the app.
 * To add a role, copy one Role(...) block, give it a new unique id, and edit the text.
 * The Careers screen, the role detail screen and the dashboard pick it up automatically.
 */
object RolesData {

    val roles: List<Role> = listOf(
        Role(
            id = "android",
            title = "Android Developer",
            icon = Icons.Rounded.Android,
            summary = "Builds native apps for billions of Android phones, tablets and watches.",
            keyTech = listOf("Kotlin", "Jetpack Compose", "Android Studio", "Gradle"),
            whatTheyDo = "Android developers design, build and ship apps for the Android platform. " +
                "They turn designs into screens with Jetpack Compose, connect apps to data " +
                "and web APIs, make sure apps run smoothly on many different devices, and " +
                "publish releases to Google Play.",
            coreSkills = listOf(
                "Kotlin programming",
                "Jetpack Compose UI",
                "App architecture (ViewModel, state)",
                "Networking and local storage",
                "Debugging and testing",
                "Git and code review",
            ),
            roadmap = listOf(
                RoadmapStep("Learn Kotlin basics", "Variables, functions, classes, lists and null safety."),
                RoadmapStep("Build your first Compose screens", "Layouts, text, buttons, images and state."),
                RoadmapStep("Navigation and lists", "Move between screens and show scrolling lists of data."),
                RoadmapStep("Data and architecture", "ViewModel, coroutines, Room or DataStore, and calling a web API."),
                RoadmapStep("Testing and polish", "Write UI tests, support dark mode, accessibility and different screen sizes."),
                RoadmapStep("Ship and show it", "Publish an app or two, keep them on GitHub, and apply for internships."),
            ),
            projectIdeas = listOf(
                "A study-timer app with notifications",
                "A campus events app that loads data from a public API",
                "A habit tracker that saves data locally",
            ),
        ),
        Role(
            id = "ios",
            title = "iOS Developer",
            icon = Icons.Rounded.PhoneIphone,
            summary = "Creates polished native apps for iPhone and iPad with Swift.",
            keyTech = listOf("Swift", "SwiftUI", "Xcode", "UIKit"),
            whatTheyDo = "iOS developers build apps for Apple devices. They write Swift, build " +
                "interfaces with SwiftUI, follow Apple's Human Interface Guidelines and publish " +
                "through the App Store. A Mac is needed to build iOS apps.",
            coreSkills = listOf(
                "Swift programming",
                "SwiftUI and UIKit",
                "Apple design guidelines",
                "Networking and persistence",
                "Xcode debugging and Instruments",
                "App Store submission",
            ),
            roadmap = listOf(
                RoadmapStep("Learn Swift basics", "Optionals, structs, closures and protocols."),
                RoadmapStep("SwiftUI fundamentals", "Views, modifiers, stacks, state and bindings."),
                RoadmapStep("Navigation and lists", "NavigationStack, List and passing data between views."),
                RoadmapStep("Data and networking", "async/await, Codable JSON and saving data on the device."),
                RoadmapStep("Testing and quality", "Unit and UI tests in Xcode, accessibility and performance."),
                RoadmapStep("Ship and show it", "Release through TestFlight or the App Store and build a portfolio."),
            ),
            projectIdeas = listOf(
                "A recipe app with favourites",
                "A weather app using a free weather API",
                "A flashcards app for your own courses",
            ),
        ),
        Role(
            id = "flutter",
            title = "Flutter / Cross-platform Developer",
            icon = Icons.Rounded.Devices,
            summary = "Writes one codebase that runs on Android, iOS and more.",
            keyTech = listOf("Dart", "Flutter", "Kotlin Multiplatform", "React Native"),
            whatTheyDo = "Cross-platform developers use frameworks like Flutter, Kotlin Multiplatform " +
                "or React Native to share code between Android and iOS. They deliver apps to both " +
                "stores faster, while still knowing enough about each platform to fix native issues.",
            coreSkills = listOf(
                "Dart (or Kotlin / JavaScript)",
                "Widget-based UI",
                "State management",
                "Calling native platform code",
                "Building for both stores",
                "Performance profiling",
            ),
            roadmap = listOf(
                RoadmapStep("Learn Dart basics", "Types, functions, classes, async and null safety."),
                RoadmapStep("Flutter widgets", "Stateless vs stateful widgets, layouts and hot reload."),
                RoadmapStep("Navigation and state", "Routing between screens and a simple state-management approach."),
                RoadmapStep("Data and packages", "HTTP, JSON, local storage and choosing packages on pub.dev."),
                RoadmapStep("Platform knowledge", "Android and iOS build basics, permissions and platform channels."),
                RoadmapStep("Ship and show it", "Release one app to both stores and document it on GitHub."),
            ),
            projectIdeas = listOf(
                "An expense splitter for friends",
                "A quiz app with a leaderboard",
                "A news reader using a public API",
            ),
        ),
        Role(
            id = "qa",
            title = "Mobile QA / Test Automation Engineer",
            icon = Icons.Rounded.BugReport,
            summary = "Finds bugs before users do and automates app testing.",
            keyTech = listOf("Espresso", "Compose Testing", "XCTest", "Appium"),
            whatTheyDo = "Mobile QA engineers plan how an app should be tested, explore it to find " +
                "bugs, and write automated tests that run on every code change. They help the whole " +
                "team ship with confidence across many devices and OS versions.",
            coreSkills = listOf(
                "Test planning and bug reports",
                "Automated UI testing",
                "A programming language (Kotlin, Swift or Python)",
                "Continuous integration (CI)",
                "Device and OS coverage",
                "Attention to detail",
            ),
            roadmap = listOf(
                RoadmapStep("Testing fundamentals", "Test cases, bug reports, and unit vs UI tests."),
                RoadmapStep("Learn a language", "Enough Kotlin, Swift or Python to write test code."),
                RoadmapStep("Platform test tools", "Espresso and Compose testing on Android, XCTest on iOS."),
                RoadmapStep("Cross-platform automation", "Appium for testing on many devices."),
                RoadmapStep("CI pipelines", "Run tests automatically on every commit."),
                RoadmapStep("Ship and show it", "Publish a test suite for an open-source app on GitHub."),
            ),
            projectIdeas = listOf(
                "A UI test suite for one of your own apps",
                "A bug-report template and test plan for an open-source app",
                "A CI workflow that runs tests on every push",
            ),
        ),
        Role(
            id = "design",
            title = "Mobile UI/UX Designer",
            icon = Icons.Rounded.Palette,
            summary = "Designs app experiences that look great and feel easy to use.",
            keyTech = listOf("Figma", "Material Design", "Apple HIG", "Prototyping"),
            whatTheyDo = "Mobile designers research what users need, sketch user flows, and create " +
                "screens and interactive prototypes. They follow platform guidelines, design for " +
                "accessibility, and work closely with developers to bring designs to life.",
            coreSkills = listOf(
                "User research and empathy",
                "Wireframes and user flows",
                "Visual design and typography",
                "Prototyping in Figma",
                "Accessibility",
                "Working with developers",
            ),
            roadmap = listOf(
                RoadmapStep("Design fundamentals", "Layout, colour, typography and visual hierarchy."),
                RoadmapStep("Learn a design tool", "Frames, components and auto layout in Figma."),
                RoadmapStep("Platform guidelines", "Material Design 3 for Android and Apple's HIG for iOS."),
                RoadmapStep("UX process", "Interviews, personas, user flows and usability testing."),
                RoadmapStep("Prototypes and handoff", "Interactive prototypes and specs developers can build from."),
                RoadmapStep("Ship and show it", "Build a portfolio with 2–3 case studies that show your process."),
            ),
            projectIdeas = listOf(
                "Redesign a campus app and test it with classmates",
                "A design system for a small app",
                "A case study for an accessibility-first app",
            ),
        ),
    )

    fun findRole(id: String?): Role? = roles.firstOrNull { it.id == id }
}
