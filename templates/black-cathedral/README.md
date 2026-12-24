# Black Cathedral — Lucifer Mobile template

Jacob's first-release template: his own build, on his own phone. Lucifer is
his; sellable per-owner variants get other names and other token sets. This
folder is the design source for that first release, not a shipped UI.

## What is here

- `lucifer_mobile_the_black_cathedral.md` — the design-token spec (palette,
  typography, spacing, motion, status taxonomy). This is the file to build
  from.
- `design_b3c56b.md` — the original design brief given to Google Stitch.
- `screens/` — 24 app screens from the corrected Stitch export (2026-12-22),
  each `code.html` (Tailwind-CDN reference markup) + `screen.png`.
- `components/` — 5 component sticker sheets (badge, button, card,
  input-field, typography).
- `litellm/litellm-config.yaml` — LiteLLM router config template. Environment
  variables only; no key values anywhere in this repo.
- `PLAN.md` — implementation order and verification steps.

## Honesty rules carried over from the audit

The first Stitch export described an enclave appliance that does not exist.
It was audited screen-by-screen against this repo and corrected twice. The
rules that came out of that audit bind this template:

- Inference is remote (Nemotron via NVIDIA's API, user's own key) or through
  a user-configured LiteLLM proxy. Never "local inference", never an NPU
  model, never an enclave.
- Sample data is labeled "Sample". Invented telemetry presented as live
  state is the failure this template exists to avoid.
- Unavailable states are first-class: no model key, Orbot dead, Termux not
  granted, VM host key not pinned, Shizuku not running.
- The wallet is receive-only. It does not send, stage, or sign.
- Verification posture is "gates clean — human validation still required".
  Never "validated".

Copy fixes applied on insertion (2026-12-22): two leftover "enclave" sample
sentences in the component sheets replaced; the seven workflow blueprint
names corrected to the real seven in `WorkflowEngine.kt`; Privacy sample no
longer claims GrapheneOS; Browser sample now says cookies are host-scoped
(not stripped); World sample command changed from `pm disable-user` to
`pm suspend`, matching the real owner operations.
