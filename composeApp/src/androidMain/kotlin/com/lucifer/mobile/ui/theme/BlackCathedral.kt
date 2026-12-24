package com.lucifer.mobile.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * THE BLACK CATHEDRAL — additive token layer (UI_DESIGN.md §3).
 *
 * Extends Morningstar; does not replace it. Use these for cathedral-specific
 * surfaces: marble strata, brass/filigree instrument details, engraved hairlines.
 * Crimson remains the only living signal; gold stays identity/instrument-only.
 */
object BlackCathedral {

    // ── marble / obsidian strata ─────────────────────────────────────
    /** Deep charcoal marble vein base for sheets and section backgrounds. */
    val MarbleDeep = Color(0xFF0B0A0C)
    /** Lifted marble for raised strata above Glass. */
    val MarbleRaised = Color(0xFF141217)
    /** Recessed marble for insets and engraved wells. */
    val MarbleRecessed = Color(0xFF080709)

    // ── brass / filigree (instrument identity, never buttons) ────────
    /** Aged brass for instrument markings and the sigil ring. */
    val Brass = Color(0xFFA8873B)
    val BrassDim = Color(0x33A8873B)
    /** Fine filigree line work, low alpha. */
    val Filigree = Color(0x2EA8873B)
    /** Engraved highlight on filigree (top-edge catch-light). */
    val FiligreeHi = Color(0x59D8BE7A)

    // ── hairlines & edges ────────────────────────────────────────────
    /** 1dp engraved hairline, barely-there. */
    val Hairline = Color(0x14FFFFFF)
    /** Hairline with a crimson cast for active enclosures. */
    val HairlineActive = Color(0x40D32F2F)
    /** Hairline with a brass cast for identity enclosures. */
    val HairlineGilded = Color(0x38C9A227)

    // ── glass layers (smoked, layered gradients, no API-31 blur) ─────
    val GlassLow = Color(0x8C0F0E10)
    val GlassMid = Color(0xB3121114)
    val GlassHigh = Color(0xD91A181C)

    // ── radial focal light behind the hero sigil ─────────────────────
    /** Center of the sigil halo; pair with transparent edge in a radial gradient. */
    val SigilHalo = Color(0x26C9A227)
    /** Ember counterpart for active/running states. */
    val EmberHalo = Color(0x1FFF4A24)

    // ── geometry ─────────────────────────────────────────────────────
    /** Main panel corner cut (spec: 12–16dp). */
    val PanelCut = 14.dp
    /** Compact chip cut. */
    val ChipCut = 6.dp
    /** Dialog shard cut. */
    val DialogCut = 16.dp
    /** Hairline stroke width. */
    val Stroke = 1.dp

    // ── motion (ms) ──────────────────────────────────────────────────
    const val ScreenTransitionMs = 220
    const val PanelExpandMs = 190
    const val PressPulseMs = 140
    const val EdgePulseMs = 600
}
