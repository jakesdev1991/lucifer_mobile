package com.lucifer.mobile.ui.theme

import android.provider.Settings
import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.EaseInOutCubic
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalContext

/**
 * Motion tokens — UI_DESIGN.md §3.5.
 *
 * Deliberate, sparse, meaningful. No looping flame wallpapers; loops are reserved for
 * "operation in progress" indicators and collapse to a static state under reduced motion.
 */
object CathedralMotion {
    /** Screen transition: deliberate fall/fade. */
    const val ScreenTransitionMs = 220

    /** Panel expansion / collapse. */
    const val PanelExpandMs = 190

    /** Primary-action press compression + energy pulse. */
    const val PressMs = 140

    /** Failure edge pulse, then static readable error. */
    const val EdgePulseMs = BlackCathedral.EdgePulseMs

    /** Success confirmation sweep (gold/ivory, restrained). */
    const val SuccessSweepMs = 700

    /** One slow orbit period for running operations. */
    const val OrbitMs = 4000

    /** Standard easings: enter deliberate, exit quick. */
    val EnterEasing: Easing = FastOutSlowInEasing
    val ExitEasing: Easing = EaseInOutCubic

    fun <T> screenSpec() = tween<T>(ScreenTransitionMs, easing = EnterEasing)
    fun <T> panelSpec() = tween<T>(PanelExpandMs, easing = EnterEasing)
    fun <T> pressSpec() = tween<T>(PressMs, easing = EnterEasing)
}

/** True when the system (or the user) asked for reduced motion. */
val LocalReducedMotion = staticCompositionLocalOf { false }

/**
 * Reads the system animator duration scale. Anything < 1 (including 0 = animations off)
 * counts as reduced motion. Provide at the app root; read via [LocalReducedMotion].
 */
@Composable
fun rememberReducedMotion(): Boolean {
    val context = LocalContext.current
    val scale = try {
        Settings.Global.getFloat(context.contentResolver, Settings.Global.ANIMATOR_DURATION_SCALE, 1f)
    } catch (_: Exception) {
        1f
    }
    return scale < 1f
}

/** Convenience wrapper: provides [LocalReducedMotion] from the system setting. */
@Composable
fun ReducedMotionProvider(content: @Composable () -> Unit) {
    CompositionLocalProvider(LocalReducedMotion provides rememberReducedMotion(), content = content)
}
