# Black Cathedral — implementation plan

First release = Jacob's own build on his phone. This plan turns the design
in this folder into the app's real UI, in order, without inventing
capabilities. Status of each step is stated plainly; nothing here is
production-ready until it is verified on the device.

## Done in the PR that added this folder

- Design inserted as-is (24 screens + 5 component sheets + token spec),
  with the copy fixes listed in `README.md`.
- LiteLLM config template (`litellm/litellm-config.yaml`), env vars only,
  key pools kept separate.
- App wiring: model calls can route through a user-configured LiteLLM proxy
  endpoint (OpenAI-compatible) when one is set in Settings; default
  behavior is unchanged (direct NVIDIA Nemotron with the user's key). The
  egress gate authorizes the actual destination either way, so a proxy is
  ledgered like any other destination, and a dead proxy is reported as a
  dead proxy — no silent fallback to direct.

## Step 1 — tokens into Compose

Extract `lucifer_mobile_the_black_cathedral.md` tokens into the existing
Morningstar theme (`ui/theme/`): obsidian/charcoal surfaces, aged gold
`#C9A449`, burgundy `#6E1D2B`, crimson `#B8293D` for danger only, ivory
text, muted silver secondary. Cinzel display, Inter UI, JetBrains Mono
diagnostics (bundle fonts; do not fetch at runtime — zero-Google rule).
Keep chamfered `ShardShape` cards; glass stays layered gradients + hairline
(minSdk 28, no backdrop blur).

## Step 2 — screens in implementation order

1. Launcher / Sanctum — app tiles with real icons, dock (Termux, Linux
   Terminal, Ashigaru, Lucifer, Dialer), app journal, natural-language bar,
   honest system posture. This is the home screen; it goes first.
2. Chat / Intelligence — tool-trace visibility from the cognition loop,
   remote-API labeling, egress-ledger line.
3. Capability directory (Tools) — the eight categories over the real
   panels, status + risk per card.
4. Work / Operations — four shell targets with per-target unavailable
   states, literal-command gate.
5. Vault + detail screens — Memory, Skills, Wallet (receive-only),
   Privacy (transport + GO DARK + ledger), Lean Verification, World.
6. Detail screens — Terminal, Agents, Workflows, Heartbeat, Recovery,
   the General, Council & Corpus, Learned Skills, Floating Companion,
   Browser.
7. Settings — regroup the existing 19 cards under the design's headings;
   keep every real control, drop none.
8. Gate + unavailable states — one literal-command gate pattern reused for
   shell, World owner actions, and wallet key generation; the five honest
   unavailable states as first-class screens.

## Step 3 — LiteLLM routing rollout

1. Run the proxy where Jacob chooses (localhost-only assumption in the
   config template; on the phone that means Termux/loopback or a LAN host
   he controls — the app treats the endpoint as a normal egress
   destination either way).
2. Set the proxy URL + proxy key in Settings; verify one chat turn routes
   through it and appears in the egress ledger under the proxy host.
3. Verify failure honesty: stop the proxy, confirm the app says the proxy
   is unreachable instead of silently going direct.
4. Only then consider per-model routing (council passes, heartbeat) —
   every routed call stays metered and ledgered; no lane runs on a
   metered quota without counting and a hard stop.

## Verification, every step

- Host harnesses (`scripts/verify_all.sh`) green before any claim.
- `assembleDebug` builds; APK installs and launches on the emulator.
- On-device (Pixel 8a) check of the exact path changed: launcher, chat
  turn, gate, proxy route, GO DARK. Emulator success is not device proof.
- Copy audit against `CAPABILITIES.md` before any screenshot leaves the
  repo: no enclave, no local model, no cold signer, sample data labeled.

## Later / explicitly not now

- Per-owner sellable variants: same structure, different tokens and name.
  Copy protection before any free beta. Not this release.
- Wallet sending, browser automation, device-wide VPN: not designed here
  because they do not exist in the app.
