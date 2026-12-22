# LUCIFER MOBILE — COMPLETE UI DESIGN SPECIFICATION
## The Morningstar Interface: Product, Visual System, Navigation and Implementation Contract

Status: Complete design brief for the replacement UI  
Target: Android / Jetpack Compose / com.lucifer.mobile  
Repository baseline reviewed: main at 755db41aa5d10b4ff62a251e9e2d1c95985d4ae0

# 1. Product vision

Lucifer Mobile should feel like a sovereign instrument panel for a powerful personal AI operating environment: not a generic chatbot, not a neon gaming dashboard, and not a pile of disconnected settings screens.

The visual identity is Luciferian / Morningstar:
- The Morningstar as light-bringer: knowledge, agency, discovery and self-direction.
- Controlled fire, shadow, forged metal, ritual geometry and deliberate power.
- Ancient celestial instruments fused with a high-end futuristic operating system.
- Obsidian, black glass, fine gold filigree, crimson energy, restrained embers and precise technical readouts.

It must feel wicked, elegant, imposing, intelligent and expensive. It must also remain exceptionally usable. The aesthetic is the atmosphere; the interaction design is the instrument.

The first screen must answer four questions:
1. Is Lucifer ready?
2. What is happening right now?
3. What needs my attention?
4. How do I invoke the capability I need?

Core principle: POWER SHOULD BE VISIBLE. COMPLEXITY SHOULD BE ORGANIZED. CONSEQUENCES SHOULD BE EXPLICIT.

Do not remove working capability to make the interface look cleaner. Reorganize and progressively disclose it.

# 2. Non-negotiable principles

1. Capability-first, not code-module-first. Organize around what the user wants to accomplish: Think, Operate, Build, Research, Remember, Verify and Protect.
2. One obvious way in. A global command surface is reachable from every major screen. Natural language is primary; direct controls remain available.
3. No hidden capabilities. Every implemented capability has a discoverable home, plain-language explanation, current status, prerequisites and clear action.
4. Honest states. Distinguish READY, SETUP REQUIRED, RUNNING, PAUSED, READ-ONLY, LIMITED, UNVERIFIED, BLOCKED, FAILED and UNAVAILABLE.
5. Progressive disclosure. Common actions first; advanced settings, policies, logs and diagnostics one layer deeper.
6. Safe by construction. Read-only actions are distinct from actions that modify the device, send data, change accounts or spend money.
7. Preserve context. Navigation must not silently discard commands, drafts, workflows, terminal sessions or browser results.
8. Thumb-first. Primary actions belong in the lower half of the phone. Minimum 48 dp touch targets.
9. OLED-native. True black is the canvas; elevated surfaces are smoky obsidian.
10. Motion has meaning. Animate state changes, focus, progress and transitions, not every object continuously.
11. Accessible by default. Support large fonts, screen readers, contrast, reduced motion, keyboard navigation and 360 dp devices.
12. No fake integrations. A health check, read-only fetch, local demo, proposal or unverified bridge must be labeled exactly that way.

# 3. Visual direction — The Black Cathedral

## 3.1 Art direction

Fuse:
- A black marble / obsidian control chamber.
- A celestial observatory with a brass astrolabe.
- An esoteric manuscript with precise geometric diagrams.
- A premium dark-mode operating system.
- A restrained cybernetic command console.

Avoid cartoon demons, clip-art pentagrams, skull wallpaper, blood splatter, flames behind every card, generic purple cyberpunk gradients and noisy particle fields. Luciferian symbolism should be intentional and geometrically sophisticated.

## 3.2 Palette

Keep color definitions centralized in ui/theme/Morningstar.kt. Existing tokens are the foundation; extend only through named theme tokens.

| Token | Direction | Use |
|---|---|---|
| Void | #000000 | OLED canvas |
| Obsidian | near-black charcoal | Sections and sheets |
| Glass | translucent smoked black | Cards and panels |
| GlassRaised | lifted black | Focused / selected surface |
| Well | deep recessed black | Inputs, terminal, code, logs |
| Crimson | deep signal red | Primary action, selected state, live / urgent |
| Ember | molten orange-red | Processing, heat, caution |
| Blood | dark oxblood | Rare decorative depth |
| Gilded | aged gold / brass | Sigils, identity, instrument details |
| Bone | warm ivory | Primary text |
| Ash | warm grey | Secondary text |
| Smoke | subdued grey | Metadata |
| Success | muted jade | Verified success only |
| Warning | amber | Caution / incomplete prerequisite |
| Error | crimson | Failure / blocked |
| Info | desaturated blue | Neutral information |

Color discipline:
- Crimson is a signal, not wallpaper. One dominant crimson focal point per viewport.
- Gold belongs to identity, instrument markings and section accents, not every button.
- Ember is reserved for active work and meaningful warnings.
- Success green appears only after a verified successful result.
- Never encode status by color alone; pair it with text and an icon or shape.
- Avoid large bright fills. Prefer dark buttons with fine edges and clear active states.

## 3.3 Typography

Use the bundled fonts consistently:
- Cinzel: wordmark, screen titles, large numerals, section indexes and ceremonial labels. Never paragraphs.
- Inter: readable prose, labels, settings, descriptions and controls.
- JetBrains Mono: terminal, code, addresses, hashes, timestamps, telemetry and audit logs.

Suggested hierarchy:
- Hero wordmark: 26–32 sp Cinzel SemiBold.
- Screen title: 20–24 sp Cinzel SemiBold.
- Section overline: 9–11 sp Cinzel, wide tracking.
- Body: 14–16 sp Inter, line height 1.45–1.55.
- Supporting copy: 12–13 sp Inter.
- Controls: 12–14 sp Inter.
- Instrument values: 11–13 sp JetBrains Mono.

Do not make important text microscopic to preserve drama.

## 3.4 Geometry and materials

Retain the existing 45-degree chamfer / shard geometry in ShardShape, but use it with restraint:
- Main panels: 12–16 dp corner cuts.
- Compact chips: clipped geometry, not a screen full of pills.
- Dialogs: shard frame with clear title, consequence statement and explicit actions.
- Thin 1 dp hairlines, inner highlights, edge gradients and restrained corner engraving.
- Simulated smoked glass via layered gradients. Do not require API-31-only blur; minSdk is 28.
- Subtle radial lighting behind the hero sigil; one focal object per screen.
- Reusable sigil divider: thin line interrupted by a small geometric mark.

Create a coherent original symbol family:
- Eight-point Morningstar: home / identity.
- Ouroboros orbit: recurring heartbeat.
- Eye within compass: observation / device awareness.
- Key / seal: permissions and owner authorization.
- Anvil / blade: terminal and building.
- Book / archive: memory and knowledge.
- Geometric gate / scales: verification and policy.
- Radiating arcs: reasoning and discovery.
- Shield / eclipse: privacy and network controls.

Use custom vector assets or Compose Canvas. No copyrighted franchise marks. Every symbol needs a label or accessible description.

## 3.5 Motion

- Screen transition: deliberate fall/fade, 180–260 ms.
- Panel expansion: 160–220 ms.
- Primary action: subtle press compression and thin energy pulse.
- Running operation: one slow orbit / needle movement plus textual progress.
- Success: restrained gold / ivory confirmation sweep; no confetti.
- Failure: brief crimson edge pulse, then static readable error.
- Clear/delete: ember disintegration only after explicit confirmation.
- Reduced-motion mode removes loops and particles but preserves state feedback.
- Never use continuous flame animation as wallpaper.

# 4. Information architecture

The current repository documents eleven major control surfaces: Terminal, Memory, Skills, Settings, Wallet, Browser, Heartbeat, Workflows, Recover, Agents and World, plus the separate Android home-screen launcher. Keep all capabilities but reorganize navigation.

## 4.1 Five primary destinations

Bottom navigation:
1. HOME — command center, system pulse, quick actions and recent activity.
2. CHAT — full assistant conversation and reasoning controls.
3. TOOLS — searchable capability library grouped by user intent.
4. WORK — workflows, terminal sessions, agents, heartbeat and recovery.
5. VAULT — memory, skills, wallet, privacy, verification and world controls.

A global command affordance remains reachable from every destination. Top-right sigil/profile control opens settings and system status.

On compact phones use icon plus short label. On wider screens use a navigation rail or persistent sidebar. Do not use a horizontally scrolling strip of eleven tabs as the only navigation.

## 4.2 Capability catalog

Organize Tools by user intent:

THINK
- Chat and deep reasoning
- Four Horsemen council
- Omega Theory corpus / offline knowledge
- Research and source reading
- Surface awareness and device facts
- Reasoning trace and confidence

OPERATE
- Local terminal
- Termux command execution and interactive PTY
- Linux VM over configured SSH
- Shizuku shell
- Floating terminal companion
- App launcher and Android Settings shortcuts

BUILD
- Workflow blueprints
- Local website staging and preview
- API starter staging
- Recovery-assisted debugging
- Formal verification workflow
- Task review and reflection

REMEMBER
- Local conversation memory and search
- Drive-backed memory retrieval when configured
- Learned skills
- Reference skill library
- Soul and agent files

RESEARCH
- Read-only browser
- Interactive WebView as a separate mode with warnings and confirmation
- Heartbeat research drafts
- Recovery research with citations

PROTECT
- Tor transport selection
- Network OFF / egress kill switch
- Egress ledger
- Privacy diagnostics
- Biometric gate and owner-action controls
- Shizuku / Dhizuku status
- World / managed profile

VERIFY
- Lean verification server
- Source preparation and pinned commit review
- Check / sorry / axioms / build / gates / verify
- Verification logs, quota, endpoint and key scopes

ASSETS
- EVM wallet address creation and native-token balance lookup
- Supported chains and wallet status
- Prominent no-send / no-recovery-export warning

Every capability tile contains:
- Name and one-sentence plain-language description.
- State label: READY, SETUP REQUIRED, RUNNING, PAUSED, READ-ONLY, LIMITED, UNVERIFIED or UNAVAILABLE.
- Prerequisite line when needed.
- Primary action.
- Details & limits expansion.
- Last-used / last-result metadata where available.
- Favorite / pin control.

Search must understand phrases and synonyms: “run a command”, “check my VM”, “remember this”, “prove Lean code”, “turn off network”. Do not search only internal class names.

# 5. Screen specifications

## 5.1 HOME — The Sanctum

This is the emotional and functional center.

Masthead:
- Morningstar sigil and LUCIFER wordmark.
- Subtitle: PERSONAL INTELLIGENCE SYSTEM.
- Compact connectivity / model indicator.
- Profile and settings access.

Hero instrument:
- Large central Morningstar astrolabe / sigil.
- Thin arcs may show battery, memory pressure and device load only when those readings are available.
- Center shows time or concise system state: READY, WORKING or ATTENTION.
- Tap opens detailed system status.
- Do not imply arcs represent AI cognition or network security if they only represent device telemetry.

Global command bar:
- Large field: “Ask Lucifer, run a task, or open a tool…”
- Sigil / cursor at leading edge.
- Mic button for press-to-talk.
- Send action.
- Tap expands to full Chat with context and target selector.
- Rotating examples may change slowly but never shift layout.

Quick actions:
- Ask Lucifer
- Open Terminal
- Start Workflow
- Search Memory
- Browse a Page
- Run Recovery
- Open Tools

Show 4–6 initially; allow customization and reordering.

Activity / attention feed:
- Active operation with progress and Stop.
- Last completed task.
- Pending user confirmations.
- Recovery issue needing review.
- Heartbeat draft ready.
- Tactician proposal awaiting approval.
- Warnings such as missing model key, Termux grant, VM host-key pin or verifier setup.

No fake live telemetry. If data has not been checked, say “Not checked” and offer a check.

## 5.2 CHAT — The intelligence surface

Chat is a first-class workspace, not a small dialog hidden behind a terminal screen.

Layout:
- Conversation timeline with clear user / Lucifer distinction.
- Streaming response and unobtrusive working indicator.
- Composer anchored above keyboard and navigation safe area.
- Mic / press-to-talk.
- Send / stop.
- Target chip: AUTO, LOCAL, TERMUX, VM, SHIZUKU or CHAT ONLY where relevant.
- Mode chip: QUICK or DEEP.
- Expandable Reasoning tray for Four Horsemen / Omega controls.
- Context chips when memory or workflow is attached.
- Tool-call trace collapsed by default; expandable per step.

Message actions:
- Copy, select, retry, continue, inspect sources and inspect reasoning trace where available.
- Terminal proposal is a structured card: target, exact command, expected effect, risk, Confirm / Cancel.
- Dangerous commands never get an unreviewed one-tap Run action.
- Clarification preserves the original request.
- Cancelled deep runs are marked CANCELLED, not FAILED.

Reasoning states:
THINKING, USING TOOL, WAITING FOR CONFIRMATION, STOPPED, COMPLETE, BLOCKED, OFFLINE.
Show elapsed time and bounded step count for deep reasoning. Confidence is a plain-language rung with evidence, not a decorative percentage. Explain model/network availability limits.

## 5.3 TOOLS — Capability discovery

Search-first layout with category filters and Frequently Used row.

Every tool detail view contains:
1. Sigil and title.
2. What it does.
3. Current availability.
4. Requirements / setup checklist.
5. Primary action.
6. Recent activity / output.
7. Safety and capability boundary.
8. Advanced settings.

Do not duplicate backend logic. Build UI adapters over current services. Use existing surface-awareness data to explain “What can Lucifer do here?” rather than asking a model to guess.

## 5.4 WORK — Operational cockpit

Work combines the workflow runner, terminal sessions, agents, heartbeat and recovery without merging their safety policies.

Sections:
- TASKS: workflow cards, blueprint picker, task state, target, current step, review, reflection, next-step proposal and explicit completion.
- TERMINAL: target selector, command input, output console, history, interactive session, floating companion and local preview controls.
- AGENTS: roster, detail, soul/mandate editor, class files, validation, enabled state and last activity. State that agent skills/triggers are routing hints, not permissions.
- HEARTBEAT: opt-in toggle, cadence estimate, separate camera consent, last session, drafts, ledger, pause and stop.
- RECOVERY: captured failure, diagnosis hypotheses, read-only probes, public research sources, proposed move, safety classification, outcome recording and lessons.

Workflow state model:
DRAFT → PLANNING → READY → RUNNING → REVIEW → REFLECTION → PROPOSED NEXT STEP → COMPLETED / BLOCKED / CANCELLED.

Never mark complete merely because a command returned exit code zero. One user-started step at a time unless the backend explicitly supports more. Keep exact target and output visible.

Terminal:
- Large selectable / copyable mono output pane.
- Target selector always visible.
- Read-only vs mutating classification next to command.
- Exact-command confirmation dialog.
- Running state has Stop.
- Termux PTY, tmux session, overlay permission and LIVE polling state are explicit.
- VM connection shows host-key pin state; missing / changed keys fail closed.
- Shizuku shows grant and actual UID, not generic “connected”.
- Local terminal explains Android app sandbox limitations.
- Local website previews say loopback-only and never imply public deployment.

## 5.5 VAULT — Persistent knowledge and trust

### Memory
- Search-first interface with recent and relevant entries.
- Filter by conversation digest, command result, heartbeat finding and Drive retrieval.
- Explain that local memory stores compact redacted digests, not a full transcript archive.
- Show storage health and cap warnings.
- Pause, clear and export separated; destructive actions require confirmation.
- Drive MCP state is separate from local memory.
- Results show provenance and timestamp.

### Skills
- Separate Learned Habits and Reference Library.
- Learned habits show confidence/status and origin: correction, procedure or directive.
- Reference skills are guidance only, never executable tools or authorization grants.
- Search by task and skill pack.
- Pause / forget controls are understandable and reversible where possible.

### Wallet
- Dedicated high-trust visual treatment.
- Show chain, address, copy, native-token balance, last refresh and RPC status.
- Creation requires confirmation and biometric gate if enforced.
- Persistent warning: no recovery/export path and no transaction sending; do not fund these wallets.
- Never show Send or imply transaction capability.
- Never show portfolio valuation unless token prices are fetched and sourced.

### Privacy & Network
- Prominent network mode: DIRECT / VIA TOR / NETWORK OFF.
- Explain scope: Lucifer's own outbound traffic, not a device-wide VPN.
- GO DARK state unmistakable and reversible.
- Egress ledger: host/path, request class, trigger, user-requested flag and outcome; never expose query strings or secrets.
- Tor circuit test is separate from an anonymity claim.
- Explain interactive WebView traffic is not covered by Lucifer's egress ledger and has its own Tor restrictions.
- Device diagnostics are read-only and scoped to Lucifer's own runtime.

### Verification
- Dashboard for Lean server endpoint, key status, scopes, quota and metering.
- Cards for check, sorry scan, axioms, build, gates and verify.
- Show pinned source commit before preparation/build.
- Confirmation explains dependency downloads and time limits.
- Results distinguish PASS, FAIL, SKIP, TIMEOUT, BLOCKED and HUMAN REVIEW REQUIRED.
- “GATES CLEAN” must not be rendered as “mathematically validated”.
- Preserve logs and source revision.

### World / device authority
- Separate Shizuku shell from Dhizuku device-owner identity.
- Explain available backend and actual capabilities.
- Every world action shows target profile/package, exact operation, consequence and required confirmation/biometric step.
- No autonomous agent, workflow, chat prompt or heartbeat may invoke owner operations.
- Protected/prohibited operations are visibly unavailable.

## 5.6 SETTINGS — Configuration, not a feature graveyard

Grouped searchable sections:
- Identity & appearance
- Model & intelligence
- Voice
- Privacy & transport
- Terminal targets
- Shizuku / Dhizuku
- Heartbeat & camera
- Memory & Drive MCP
- Verification server
- Wallet
- Notifications / background behavior
- Diagnostics & export
- About / capability status

Every row shows current value/status, one-sentence explanation, setup/edit action, risk/data-sharing note where applicable and last-checked timestamp for connection settings.

Secrets must never be displayed after save. Provide set / replace / remove and test connection where appropriate. No secrets in logs, analytics, screenshots or previews.

# 6. Global interaction patterns

## 6.1 Natural-language routing

The user should be able to say:
- “Open my terminal.”
- “Run git status in Termux.”
- “Check whether my VM is reachable.”
- “Search memory for the Omega protocol.”
- “Start the software-change workflow.”
- “Show my active agents.”
- “Turn Lucifer's network off.”
- “Explain what you can do from this screen.”

Route to a visible intent preview before consequential operations. Preserve deterministic routing and existing backend policies.

## 6.2 Confirmation standard

For any operation that changes state, sends information externally, starts a background service, creates a wallet or performs owner-level action, show:
- ACTION: exact operation.
- TARGET: device, profile, host, network or provider.
- DATA: what leaves the device, if anything.
- EFFECT: what changes and reversibility.
- RISK: level plus explanation.
- COST: API usage, quota or payment if applicable.
- Buttons: Confirm action and Cancel.

For terminal commands show the exact command, not a paraphrase. Confirmation is consent, not a sandbox; state that for shell commands.

## 6.3 Universal async states

Every asynchronous panel implements:
- Idle
- Loading / connecting
- Running with progress or bounded step count
- Success only after actual result
- Empty
- Needs setup
- Offline
- Permission denied
- Blocked by policy
- Failed with actionable error
- Cancelled
- Stale / last checked

No spinner without timeout or cancellation path. No empty screen without explanation and next action.

## 6.4 Background services

Heartbeat and Tactician are explicit opt-in services. Show notification state, pause/stop, last run and next expected window. Android may defer work; do not promise exact schedules. Camera consent is separate. Distinguish a draft/proposal from a sent/published/executed result.

# 7. Responsive behavior

Phone 360–430 dp:
- Five-item bottom nav.
- One-column content.
- Primary actions at thumb height.
- No dense multi-column dashboard.
- Bottom sheets for secondary controls and confirmations.

Large phone / foldable:
- Two-column capability catalog where useful.
- Persistent context rail for active task/terminal.
- Master-detail for memory, agents and workflows.

Tablet / landscape:
- Navigation rail or sidebar.
- Master-detail content.
- Terminal output in main pane; target/session controls in side pane.
- Use width for evidence and metadata, not oversized empty cards.

Insets / keyboard:
- Respect status/navigation bars and IME.
- Composer remains visible above keyboard.
- No bottom-nav overlap with gesture area.
- Dialogs fit small landscape screens and font scaling.

# 8. Accessibility

- Minimum 48 dp touch targets.
- Body text at least 14 sp by default; support system font scaling without clipping.
- WCAG AA contrast target for text and important controls.
- Content descriptions for non-decorative icons and sigils.
- Focus order follows visual order.
- Keyboard navigation.
- Reduced-motion mode disables particles, breathing loops and nonessential transitions.
- Never use red/green alone for status.
- Terminal/logs support text selection and copy.
- Destructive actions use explicit labels and confirmation.
- Voice is optional; every voice action has a text alternative.
- No gesture-only actions or hidden long-press requirements.

# 9. Technical implementation architecture

Do not rewrite service logic just to achieve the new UI. Map each current panel to its state holders, service classes and callbacks. Build a presentation layer that consumes existing state and invokes existing use cases.

Suggested UI organization (proposed; do not duplicate or move backend packages merely to match names):

ui/app: LuciferAppScaffold, MainNavigation, GlobalCommandBar, GlobalStatus  
ui/home: SanctumScreen, MorningstarInstrument, QuickActions, ActivityFeed  
ui/chat: ChatScreen, MessageItem, CommandProposalCard, ReasoningTrace  
ui/tools: ToolsScreen, CapabilityCatalog, CapabilityDetailScreen, CapabilityRegistryUi  
ui/work: WorkScreen, TasksScreen, TerminalScreen, AgentsScreen, HeartbeatScreen, RecoveryScreen  
ui/vault: VaultScreen, MemoryScreen, SkillsScreen, WalletScreen, PrivacyScreen, VerificationScreen, WorldScreen  
ui/settings: SettingsScreen  
ui/components: ShardCard, SigilIcon, StatusMark, StatePanel, EmptyState, ConfirmActionSheet, SearchField, SectionHeader, InstrumentReadout  
ui/theme: Morningstar, shapes, typography and motion tokens

Implementation rules:
- Use one navigation/state model; do not scatter tab indexes and booleans across giant composables.
- Prefer screen-level ViewModels/state holders and immutable UI state.
- Keep network, terminal, wallet, biometric and owner operations off the main thread.
- UI observes operation state; never invent success locally.
- Preserve process-death recovery for workflows and existing persistent sessions.
- Avoid duplicate API calls caused by recomposition.
- Use stable IDs for tasks, messages, agents, memory records and terminal sessions.
- Keep accessibility semantics in reusable components.
- Centralize colors, dimensions, typography, shapes and motion.
- No direct color literals outside theme.
- Avoid new dependencies unless need, license and size impact are understood.
- Guard API-level calls for minSdk 28.

# 10. Capability truth contract

Use the capability inventory and current runtime state. The following is the repository-documented baseline; verify active source before wiring each screen because docs and code can drift.

| Capability | UI may present as | UI must not claim |
|---|---|---|
| Nemotron assistant | Model-backed chat when configured; offline/fallback otherwise | Always-online or local model |
| Four Horsemen | Multi-pass model council | Four independent local agents |
| Omega corpus | Offline bundled knowledge; optional live overlay/MCP | Complete or externally verified theory |
| Local memory | Compact local digests and search | Full transcript archive |
| Drive memory MCP | Read-only retrieval when configured | Local synced archive or write/sync |
| Learned skills | Bounded behavioral habits | Permission grants or executable tools |
| Reference skills | Searchable guidance | Runnable tools or authorization |
| LOCAL terminal | Android app-sandbox commands | Root shell |
| TERMUX | External Termux command/PTY bridge when configured | Always available without setup |
| VM | SSH into configured guest with pinned host key | Direct AVF shell without SSH bridge |
| SHIZUKU | UserService shell at reported UID/grant | Root unless UID is actually 0 |
| Android Settings | Open supported system Settings pages | Silently change protected toggles |
| Read-only browser | Fetch public HTTPS page text | Login, click, submit, purchase or persistent authenticated session |
| Interactive WebView | Separate interactive mode with warnings and confirmation | Tor / egress-ledger coverage it does not have |
| Workflow runner | Bounded user-stepped workflows with review/reflection | Autonomous completion |
| Recovery | Read-only probes/research and proposed repair | Automatic repair without confirmation |
| Heartbeat | Opt-in idea/research sessions and local drafts | Posting, deployment, command execution or exact scheduling |
| Tactician / General | Opt-in observation and approval-required proposals | Autonomous changes or private data it does not collect |
| Wallet | EVM address creation and native-token balance lookup | Key recovery/export, token valuation, signing, sending or funding safety |
| Lean verifier | Remote Lean checks/build/gates with source pinning | Human validation or proof of physical truth |
| World | Explicit owner/profile actions through available backend | Agent/chat/workflow autonomous owner operations |
| Kai | Health/ping where wired | Deployment if deploy path is incomplete |
| Network / Tor | Lucifer's own egress transport and kill switch | Device-wide VPN or guaranteed anonymity |
| Camera | Separate heartbeat still-capture consent | General surveillance or continuous camera access |

If a runtime prerequisite is absent, show the capability with its requirement and a setup action, not a dead button.

# 11. Component anatomy

Home:
- Full-bleed Void background.
- Subtle radial glow around central sigil.
- Wordmark in upper third.
- Instrument occupies no more than 35% of initial viewport height.
- Command field immediately below.
- Quick actions and activity feed below the fold.

Capability card:
- Small sigil, title and short description.
- State marker.
- Prerequisite / last-run metadata.
- One primary action.
- Details chevron.
- No oversized decorative image pushing action off-screen.

Operation card:
- Operation title and target.
- Current state / elapsed time.
- Step progress and output preview.
- Stop / review / resume as appropriate.
- Expandable evidence and logs.

Confirmation sheet:
- Explicit title, e.g. “Confirm terminal command”.
- Exact consequence and target.
- Data egress / cost note.
- Risk statement.
- Clearly differentiated Cancel and Confirm buttons.

Status marker:
- Small sigil plus text, never color-only.
- Ready / Running / Setup required / Read-only / Limited / Unverified / Failed.

# 12. Build plan and acceptance criteria

Phase 0 — Inventory and baseline
- Read current MainActivity, launcher, panels, state models, service APIs, navigation and theme.
- Produce a screen-to-capability matrix including every action, callback and safety boundary.
- Record current build/test commands and baseline.
- Identify stale, unreachable, duplicated or unwired UI.
- Do not delete a capability because it is inconvenient to expose.

Phase 1 — Design system
- Refine Morningstar tokens, typography, shapes, sigils, spacing, elevation and motion.
- Build reusable card, section, status, input, confirmation, loading, empty and error components.
- Add previews for 360 dp width, large font and landscape.
- Verify content descriptions.

Phase 2 — Navigation and Home
- Implement five destinations and global command entry.
- Build Home with real telemetry, quick actions, active operation and attention feed.
- Add route persistence and back behavior.
- Preserve separate Android launcher role; do not confuse system launcher with in-app command center.

Phase 3 — Chat and Tools
- Build full chat workspace and structured command proposal cards.
- Build capability catalog and detail views.
- Ensure all current modules are reachable.
- Add search synonyms and favorites.

Phase 4 — Work
- Integrate workflows, terminal, agents, heartbeat and recovery.
- Preserve target selection, step review, stop/cancel and confirmation.
- Make runtime and prerequisite states visible.

Phase 5 — Vault and Settings
- Integrate memory, skills, wallet, privacy, verification and world.
- Keep high-trust flows separate and explicit.
- Add grouped searchable settings and credential handling.

Phase 6 — Polish and verification
- Run all existing host verification scripts and CI.
- Run Gradle assembleDebug with the repository's actual toolchain.
- Install and test on a physical Pixel-class device at 360–430 dp.
- Test keyboard, font scaling, TalkBack, reduced motion, process recreation, offline mode, denied permissions and missing prerequisites.
- Capture Home, Chat, Tools, Terminal, Workflow, Memory, Privacy, Wallet, Verification and Settings screenshots.
- Verify no button is decorative or inert.
- Verify all labels match backend behavior and all status states are truthful.

Definition of done:
- Every existing capability is discoverable within two navigational actions from Home.
- Common actions (chat, terminal, memory search, workflow start) take no more than two taps before entering the task.
- No horizontal tab strip is required to discover major capabilities.
- Consequential actions show exact target/effect and explicit confirmation.
- Every async operation has loading, error, empty, unavailable and cancellation behavior where applicable.
- No success state appears without successful backend result.
- No regression in terminal, workflow, memory, browser, wallet, heartbeat, recovery, agents, privacy, verification or world.
- Build and host tests pass; device test status is reported separately.
- Finished UI is unmistakably Luciferian without sacrificing readability or usability.

# 13. Instructions to the implementing AI

You are the senior Android product designer and Jetpack Compose engineer responsible for implementing this specification in the existing Lucifer Mobile repository. Deliver a working interface, not a mockup.

1. Read this document and current repository source. Active source is implementation truth; docs are claims to verify.
2. Produce the complete capability-to-screen mapping before editing. Include every existing button, setting, panel, service action and safety boundary.
3. Preserve backend behavior. Do not replace working functionality with fake data, demo callbacks, placeholder buttons or static mock screens.
4. Do not claim a capability is implemented until its service path is connected and exercised.
5. Implement the design system and navigation in small coherent commits. Keep the app buildable after each phase.
6. Reuse existing Morningstar colors, fonts, shapes, effects and service classes where appropriate; improve them rather than introducing a contradictory design language.
7. Keep backend operations behind existing service/policy boundaries. Never bypass terminal confirmation, egress policy, biometric gates, wallet restrictions, verifier quotas or WorldCharter.
8. Do not add permissions, root behavior, hidden APIs, device-wide VPN, transaction signing or background autonomy as part of a UI task.
9. Keep limitations and setup visible. “Unavailable” is valid; fake functionality is not.
10. Add Compose previews and UI tests for reusable components and critical flows. Test state transitions, not only screenshots.
11. Run verification scripts and Gradle build using the actual available toolchain. Report PASS, SKIP and FAIL separately. SKIP is not PASS.
12. Test on real device or emulator when available. If unavailable, state exactly what was not tested.
13. At completion report files changed, capability mapping, screenshots, tests/build results, remaining blockers and capabilities that could not be surfaced without backend changes.
14. Do not stop after Home. The requirement is a complete UI covering all capabilities.

First deliverable: capability inventory + proposed screen map + implementation plan.  
Final deliverable: fully wired UI, design-system components, tests and honest verification report.

# 14. Final creative direction

The finished app should look like an ancient celestial intelligence rebuilt as a modern instrument: black obsidian, engraved geometry, dark crimson energy, aged gold, ivory typography, precise telemetry and restrained motion.

It should be beautiful enough to feel like a distinct product, but clear enough that a person can find a capability without learning the architecture.

THE AESTHETIC SHOULD SAY “POWER”. THE INTERACTION SHOULD SAY “CONTROL”. THE SYSTEM SHOULD ALWAYS TELL THE TRUTH.
