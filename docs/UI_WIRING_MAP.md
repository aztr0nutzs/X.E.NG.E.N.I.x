# UI Wiring Map

## Entry Points
- WebView URL: https://appassets.androidplatform.net/assets/www/index.html
- Entry HTML: app/src/main/assets/www/index.html
- App routing root: React app in app/src/main/assets/www/script.js

## Routes / Views
| Route/State | View File | Mount Point | Notes |
| --- | --- | --- | --- |
| lobby | app/src/main/assets/www/script.js | #root | Image-plate lobby with hitboxes aligned to xen_lobby.png. |
| sequencer | app/src/main/assets/www/script.js | #root | Sequencer wheel image xen_wheel.png with hitboxes. |
| knct4-intro | app/src/main/assets/www/script.js | #root | Intro screen xen_knxt1.png with Next/Back hitboxes. |
| knct4-help | app/src/main/assets/www/script.js | #root | Help screen xen_knxt2.png with Start/Back hitboxes. |
| knct4 | app/src/main/assets/www/script.js | #root | Connect-4 image xen_knxt4.png with grid hitboxes. |
| knct4-complete | app/src/main/assets/www/script.js | #root | Completion screen xen_knxt3.png with Rematch/Lobby hitboxes. |
| slot | app/src/main/assets/www/script.js | #root | Slot image xen_slot.png with spin/back/bet hitboxes. |
| store | app/src/main/assets/www/script.js | #root | Store image xen_store.png with back hitbox. |
| settings | app/src/main/assets/www/script.js | #root | Settings screen uses lobby image with back hitbox. |

## Components
| Component | File | Props/State | Notes |
| --- | --- | --- | --- |
| ScreenPlate | app/src/main/assets/www/script.js | model, children | Maintains exact aspect ratio for image plate. |
| Hitbox Router | app/src/main/assets/www/script.js | hitbox arrays | Pointer events are mapped to image-space coordinates. |

## Handlers
| Handler | Defined In | Bound In | Trigger | Notes |
| --- | --- | --- | --- | --- |
| runAction | app/src/main/assets/www/script.js | App | data-action / onClick | Central action dispatcher. |
| actionHandlers | app/src/main/assets/www/script.js | App | Hitboxes | Routes to lobby targets and mode actions. |
| knctDrop | app/src/main/assets/www/script.js | Knct4Screen | Grid hitboxes | Drops chips in column. |

## Assets
| Asset | Reference Location | Resolved Path | Status |
| --- | --- | --- | --- |
| xen_lobby.png | Lobby screen | app/src/main/assets/www/imgs/xen_lobby.png | OK |
| xen_knxt4.png | Connect-4 screen | app/src/main/assets/www/imgs/xen_knxt4.png | OK |
| xen_knxt1.png | KNXT-4 intro | app/src/main/assets/www/imgs/xen_knxt1.png | OK |
| xen_knxt2.png | KNXT-4 help | app/src/main/assets/www/imgs/xen_knxt2.png | OK |
| xen_knxt3.png | KNXT-4 complete | app/src/main/assets/www/imgs/xen_knxt3.png | OK |
| xen_slot.png | Slot screen | app/src/main/assets/www/imgs/xen_slot.png | Missing |
| xen_wheel.png | Sequencer screen | app/src/main/assets/www/imgs/xen_wheel.png | OK |
| xen_store.png | Store screen | app/src/main/assets/www/imgs/xen_store.png | OK |
