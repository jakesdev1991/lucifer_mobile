# Lucifer Mobile work checkpoint (2026-12-23)
Unit 1 DONE: state verified. ~/lucifer_mobile was on main, 11 behind origin/main, clean. Branched feat/lucifer-mobile-work from origin/main (3b09602). Note: earlier PR #7 work (Black Cathedral template + harness fix efe1f05) lives in worktree /home/jake/lucifer_mobile-pr7 on feat/black-cathedral-template, pushed; CI green; NOT merged. Local main untouched.
Unit 2 pending: Black Cathedral tokens, additive only.
- Unit 2 DONE: BlackCathedral.kt additive tokens (marble/brass/filigree/hairline/glass/halo/cuts/motion); compileDebugKotlin PASS; local.properties sdk.dir fixed to ~/android-sdk (was stale android-build-tools path).
- Unit 3 next: per UI_DESIGN.md next section (3.4 geometry / reusable sigil divider or per spec order).
- Unit 3 DONE: SigilDivider.kt (hairline + eight-point star mark, gilded default, crimson for live seams); compileDebugKotlin PASS.
- Unit 4 next: next spec section — 3.5 motion tokens/reduced-motion hook or 4.x navigation per UI_DESIGN.md order.
- Unit 4 DONE (superseded by merge): originally proxy-first LiteLLM route with silent fallback (litellm_base_url.txt / litellm_model.txt / litellm_key.txt). On merging feat/black-cathedral-template the LiteLLM implementation was unified to the route.endpoint egress design: config/litellm_proxy_url.txt + encrypted litellm_proxy_key.txt via SecretStore; NetworkGuard authorizes the ACTUAL endpoint (direct NVIDIA or proxy); NO silent fallback to direct when the proxy fails — the failure is reported instead; Settings UI card "LITELLM PROXY (OPTIONAL)" wired to NemotronClient.saveProxyKey. The proxy-first/silent-fallback variant was discarded.
- Unit 5 DONE (spec Unit 4): Motion.kt — CathedralMotion duration/easing tokens, LocalReducedMotion + rememberReducedMotion (system ANIMATOR_DURATION_SCALE), ReducedMotionProvider; compileDebugKotlin PASS. Numbering note: LiteLLM work was logged as "Unit 4" earlier.
- Unit 6 next: UI_DESIGN.md section 4 (Information architecture) review or wire CathedralMotion into MainActivity root.
- Unit 6 DONE: ReducedMotionProvider wired inside LuciferTheme (covers MainActivity + Launcher); compileDebugKotlin PASS. Loops can now read LocalReducedMotion.
- Unit 7 next: conform one animated component (e.g. LuciferIcon orbit) to LocalReducedMotion, or proceed to UI_DESIGN.md section 4 IA.
- Unit 7 DONE: reduced motion consumed by LuciferIcon (no particles/glow), SigilClock (orbit frozen), rememberBreathingAmount (static mid); compileDebugKotlin PASS. Loops elsewhere (TabBar/AnimatedPanels) still unconformed.
- Unit 8 next: UI_DESIGN.md section 4 information architecture, or conform remaining animators.
- Unit 8a DONE: TabBar reduced-motion conformance — snap() specs for tab-scale/tab-alpha under LocalReducedMotion; breath already static via rememberBreathingAmount; compileDebugKotlin PASS (JDK 21). Note: lucifermcp index rebuild blocked (vec0 384→1024 dim mismatch, owner-gated per docs/SEARCH_REBUILD.md); text search + read_slice used instead. Index stale (2026-12-23).
- Unit 8b next: AnimatedPanels (AnimatedMemoryPanel/AnimatedSkillsPanel/AnimatedVisibility section) reduced-motion conformance.
- Unit 8b DONE: AnimatedPanels (SkillCard) reduced-motion conformance — snap() for toggleAnim + AnimatedVisibility enter/exit; compileDebugKotlin PASS (pre-existing unused-param warning isSearching untouched).
- Unit 8c next: sweep remaining animators (grep animate*/infiniteTransition across ui/) for any left unconformed.
