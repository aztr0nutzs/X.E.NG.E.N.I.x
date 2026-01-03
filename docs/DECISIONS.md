# Decisions

## 2025-01-01: Image-Plate Rendering for UI Fidelity
- Context: React layout screens did not match the authoritative reference images.
- Decision: Render each screen as a fixed image plate with hitboxes mapped to reference pixel coordinates.
- Alternatives: Incremental CSS/layout tuning (rejected; insufficient fidelity).
- Consequences: Visuals are exact to PNGs; interactivity limited to mapped hitboxes.

## 2025-01-01: Cache Busting for WebView Assets
- Context: WebView could serve stale HTML/CSS/JS after rebuilds.
- Decision: Disable WebView cache and clear cache/history on app start.
- Alternatives: Versioned URL query params (rejected; still susceptible to stale cache).
- Consequences: Debug builds always load the latest assets.

## 2025-01-03: Image-Space Hitbox Routing
- Context: Percent-based hitboxes drifted across devices and were hard to verify.
- Decision: Use a single coordinate space based on image native dimensions and convert pointer coordinates to image space for hit-testing.
- Alternatives: Percentage-based hitboxes (rejected; inaccurate across aspect ratios).
- Consequences: Hitbox definitions map 1:1 to pixel coordinates in reference images.

## 2025-01-03: Unified Run State for All Modes
- Context: Mode-specific logic caused inconsistent meter updates and end-state handling.
- Decision: Centralize stability/contamination/alarm with shared `applyDelta` and shared end states.
- Alternatives: Per-mode meter tracking (rejected; inconsistent and error-prone).
- Consequences: All modes update meters consistently and honor shared win/fail rules.
