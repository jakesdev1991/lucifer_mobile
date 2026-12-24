---
name: "The Black Cathedral — Lucifer Mobile"
description: "A dark-mode personal intelligence operating system combining celestial observatory geometry, obsidian glass surfaces, aged gold accents, and precision diagnostic typography."
---

## Overview

**The Black Cathedral** is the design system for **Lucifer Mobile**, an advanced personal intelligence and Android control environment. It fuses four distinct atmospheres into a single cohesive operating system:

- A sophisticated **celestial observatory** (orbital rings, Morningstar eight-pointed star geometry, constellation alignments).
- An ancient, **forbidden knowledge archive** (engraved proportions, restrained serif display titles, warm ivory ink).
- A **futuristic command center** (live telemetry, tool execution traces, terminal diagnostics).
- A **premium intelligence operating system** (precision instrument restraint, zero visual clutter).

**Target Platform:** Android-first mobile (`390px` base viewport, scaling cleanly to smaller handsets and tablets).

### Do's and Don'ts

- **Do** use restraint: let obsidian negative space, fine `1px` gold or hairline borders, and subtle tonal layering carry the hierarchy.
- **Do** distinguish dangerous or consequential operations (crimson/burgundy) from routine actions.
- **Do** clearly differentiate system states: `available`, `unavailable`, `disconnected`, `running`, `completed`, `failed`, and `awaiting approval`.
- **Don't** make it look like a generic Android Material app, a gaming UI, a cartoon demonic theme, a generic hacker dashboard, or a basic dark-mode chatbot.
- **Don't** overuse gold, glowing neon borders, heavy drop shadows, or decorative animations.
- **Don't** imply a capability is active simply because a button exists.

## Colors

The palette is strictly dark-mode and intentionally restrained: **Obsidian Black** (`#09090C`) and **Deep Charcoal** (`#121216`–`#25252D`) form the architectural depth. **Aged Gold** (`#C9A449`) is the singular highlight for focal controls and celestial geometry. **Dark Burgundy** (`#6E1D2B`) provides subtle atmospheric warmth, while **Crimson** (`#B8293D`) is reserved exclusively for alerts and dangerous operations. **Warm Ivory** (`#EDE8DF`) and **Muted Silver** (`#8A8478`) anchor all typography and hairline borders.

```yaml
colors:
  # Surfaces (Obsidian to Deep Charcoal)
  background: "#09090C"
  on-background: "#EDE8DF"
  surface: "#121216"
  on-surface: "#EDE8DF"
  surface-container-lowest: "#0E0E12"
  surface-container-low: "#17171C"
  surface-container: "#1C1C22"
  surface-container-high: "#25252D"
  surface-variant: "#2A2418"
  on-surface-variant: "#B8B2A6"

  # Accents (Aged Gold & Dark Burgundy)
  primary: "#C9A449"
  on-primary: "#1A1405"
  primary-container: "#9E7F34"
  on-primary-container: "#1D1B18"
  secondary: "#6E1D2B"
  on-secondary: "#F5E6E8"

  # Alerts, Status & Hairlines (Crimson, Sage, Muted Silver)
  error: "#B8293D"
  on-error: "#FFF5F6"
  error-container: "#7A1624"
  on-error-container: "#FFDADB"
  success: "#5E9E78"
  on-success: "#091A10"
  outline: "#8A8478"
  outline-variant: "#3A352A"
```

## Typography

A three-voice typographic hierarchy balances ceremonial authority with technical precision:

- **Display (`Cinzel`):** Used for Sanctum titles, destination headers, and celestial centerpiece labels. Set with generous tracking.
- **Interface (`Inter`):** Used for all body copy, controls, navigation, and structured metadata.
- **Diagnostics & Terminal (`JetBrains Mono`):** Used for terminal output, agent IDs, timestamps, cryptographic hashes, and system telemetry.

```yaml
typography:
  display-lg:
    fontFamily: "Cinzel"
    fontSize: 36px
    fontWeight: 600
    lineHeight: 42px
    letterSpacing: 1.5px
  display-lg-mobile:
    fontFamily: "Cinzel"
    fontSize: 28px
    fontWeight: 600
    lineHeight: 34px
    letterSpacing: 1px
  headline-lg:
    fontFamily: "Cinzel"
    fontSize: 24px
    fontWeight: 600
    lineHeight: 30px
    letterSpacing: 0.75px
  headline-md:
    fontFamily: "Cinzel"
    fontSize: 20px
    fontWeight: 500
    lineHeight: 26px
    letterSpacing: 0.5px
  title-lg:
    fontFamily: "Inter"
    fontSize: 18px
    fontWeight: 600
    lineHeight: 24px
    letterSpacing: -0.1px
  title-md:
    fontFamily: "Inter"
    fontSize: 16px
    fontWeight: 600
    lineHeight: 22px
    letterSpacing: 0px
  body-lg:
    fontFamily: "Inter"
    fontSize: 15px
    fontWeight: 400
    lineHeight: 22px
    letterSpacing: 0px
  body-md:
    fontFamily: "Inter"
    fontSize: 14px
    fontWeight: 400
    lineHeight: 20px
    letterSpacing: 0px
  body-sm:
    fontFamily: "Inter"
    fontSize: 12px
    fontWeight: 400
    lineHeight: 16px
    letterSpacing: 0.1px
  label-lg:
    fontFamily: "Inter"
    fontSize: 13px
    fontWeight: 600
    lineHeight: 18px
    letterSpacing: 0.4px
  label-md:
    fontFamily: "Inter"
    fontSize: 12px
    fontWeight: 500
    lineHeight: 16px
    letterSpacing: 0.5px
  label-sm:
    fontFamily: "Inter"
    fontSize: 12px
    fontWeight: 500
    lineHeight: 14px
    letterSpacing: 0.6px
  mono-md:
    fontFamily: "JetBrains Mono"
    fontSize: 13px
    fontWeight: 400
    lineHeight: 18px
    letterSpacing: 0px
  mono-sm:
    fontFamily: "JetBrains Mono"
    fontSize: 12px
    fontWeight: 400
    lineHeight: 16px
    letterSpacing: 0.2px
```

## Layout & Spacing

Designed Android-first for a `390px` mobile viewport with comfortable `44px–48px` minimum touch targets and generous breathing room. A strict `4px` / `8px` spatial rhythm separates internal component padding from page-level section gaps.

```yaml
spacing:
  gutter-xs: 4px
  gutter-sm: 8px
  gutter-md: 12px
  gutter-lg: 16px
  gutter-xl: 24px
  section: 32px
  page-margin: 16px
```

## Elevation & Depth

Hierarchy is achieved through **tonal layering** and **fine hairline borders** rather than heavy drop shadows:

- **Obsidian Glass Panels:** Translucent `surface-container` layers (`rgba(19, 19, 23, 0.84)` with subtle `backdrop-filter: blur(12px)`) over `background`.
- **Fine Gold & Hairline Borders:** `1px solid` borders using `outline-variant` (`#4D4637`) for structural panels, and `primary-container` (`#C9A449` at 30–50% opacity) for active or elevated focal cards.
- **Delicate Radial Gradients:** Subtle centered obsidian-to-burgundy or obsidian-to-gold radial glows behind the Morningstar centerpiece—never harsh neon outlines.
- **Engraved Geometric Details:** Fine orbital rings, eight-pointed Morningstar motifs, and symmetrical sigil dividers rendered as crisp `1px` vector lines at low opacity (`15%–25%`).

## Shapes

Architectural, faceted, and slightly sharp—avoiding overly bubbly pill-everything aesthetics. Cards and panels use crisp `8px` to `12px` corners, with `2px–4px` micro-chamfers for terminal blocks and badges.

```yaml
rounded:
  xs: 2px
  sm: 4px
  DEFAULT: 8px
  md: 10px
  lg: 14px
  xl: 20px
  full: 9999px
```

## Motion & Micro-interaction

Motion is deliberate, weighted, and astronomical—like brass instrument rings locking into alignment. Nothing bounces, and nothing loops purely for decoration. Respect `prefers-reduced-motion`.

```yaml
motion:
  state-change:
    duration: 120ms
    delay: 0ms
    timingFunction: cubic-bezier(0.2, 0, 0, 1)
  surface-enter:
    duration: 240ms
    delay: 0ms
    timingFunction: cubic-bezier(0.16, 1, 0.3, 1)
  surface-exit:
    duration: 160ms
    delay: 0ms
    timingFunction: cubic-bezier(0.4, 0, 1, 1)
  celestial-align:
    duration: 420ms
    delay: 0ms
    timingFunction: cubic-bezier(0.22, 1, 0.36, 1)
```

## Voice & Content Strategy

- **Tone:** Calm, precise, authoritative, and unsentimental. Never chatty, cute, or theatrical.
- **Capitalization:** Title Case for `Cinzel` destination headers (`The Sanctum`, `Operations Center`); Sentence case for body copy, status descriptions, and action labels.
- **Action Labels:** Clear verb-object phrases (`Execute workflow`, `Revoke permission`, `Inspect trace`), never vague `OK` or `Submit`.
- **Consequential Actions:** Destructive or high-privilege actions use crimson accents, explicit risk summaries, and confirmation steps.
- **Status Taxonomy:** Always distinguish `Available`, `Unavailable`, `Disconnected`, `Running`, `Completed`, `Failed`, and `Awaiting Approval` with both color and explicit text/iconography.

## Application Architecture

Lucifer Mobile is organized around five primary destinations plus Settings:

1. **HOME — THE SANCTUM:** Central command environment with Lucifer intelligence status, Morningstar visual centerpiece, active agent telemetry, background activity, memory/resource indicators, quick capability access, and conversational entry.
2. **CHAT — INTELLIGENCE:** Conversational intelligence interface with rich message rendering, tool execution visibility, expandable execution traces, active agent & memory context, and clear distinction between *thinking*, *responding*, and *executing*.
3. **TOOLS — CAPABILITY DIRECTORY:** Searchable directory organized into `THINK`, `OPERATE`, `BUILD`, `REMEMBER`, `RESEARCH`, `PROTECT`, `VERIFY`, and `ASSETS`, each with symbol, description, availability status, and permission/safety metadata.
4. **WORK — OPERATIONS CENTER:** Active execution management for `Terminal`, `Agents`, `Workflows`, `Heartbeat`, `Recovery`, task monitoring, and execution logs/approvals.
5. **VAULT — KNOWLEDGE AND CONTROL:** Organized environment for `Memory`, `Skills`, `Wallet`, `Privacy`, `Verification`, and `World/Device` controls.
6. **SETTINGS:** Intelligence configuration, connections, permissions, notifications, privacy, appearance, storage, and system diagnostics.

## Components

Component implementations live as individual HTML sticker sheet files in
`components/`. Each file contains the canonical, styled HTML components with
`<!-- COMPONENT: name -->` comment markers. Read each file before use.

- **Badge** → `@components/badge.html` — `badge-numeric`, `badge-dot`
- **Button** → `@components/button.html` — `button-primary`, `button-icon`, `button-with-icon`
- **Card** → `@components/card.html` — `card-elevated`, `card-action`, `card-interactive`, `card-interactive-2`
- **Input Field** → `@components/input-field.html` — `input-field-text`, `input-field-icon`
- **Typography** → `@components/typography.html` — `typography-display`, `typography-body`, `typography-label`
