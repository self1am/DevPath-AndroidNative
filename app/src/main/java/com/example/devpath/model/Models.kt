package com.example.devpath.model

import androidx.compose.ui.graphics.vector.ImageVector

// Plain Kotlin data classes: they just hold data, no UI code.

/** One step on a learning roadmap, e.g. "Learn Kotlin basics". */
data class RoadmapStep(
    val title: String,
    val detail: String,
)

/** A mobile career role, e.g. "Android Developer". */
data class Role(
    val id: String,
    val title: String,
    val icon: ImageVector,
    val summary: String,
    val keyTech: List<String>,
    val whatTheyDo: String,
    val coreSkills: List<String>,
    val roadmap: List<RoadmapStep>,
    val projectIdeas: List<String>,
)

/** The filter categories shown as chips on the Resources screen. */
enum class ResourceCategory(val label: String) {
    Android("Android"),
    IOS("iOS"),
    Flutter("Flutter"),
    Testing("Testing"),
    Design("Design"),
}

/** A free or low-cost learning resource that opens in the browser. */
data class LearningResource(
    val title: String,
    val provider: String,
    val description: String,
    val url: String,
    val category: ResourceCategory,
    val isFree: Boolean = true,
)

/** A multiple-choice quiz question. [correctIndex] points into [options]. */
data class QuizQuestion(
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
)
