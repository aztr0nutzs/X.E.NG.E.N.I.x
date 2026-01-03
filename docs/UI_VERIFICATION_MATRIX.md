# UI Verification Matrix

| Scenario | Device/Size | Expected | Status | Notes |
| --- | --- | --- | --- | --- |
| Lobby renders | 1024×1536 ref | Matches xen_lobby.png | Pending | Use image plate render. |
| Sequencer renders | 512×1050 ref | Matches xen_wheel.png | Pending | Image plate scale only. |
| KNXT-4 intro renders | 1024×1024 ref | Matches xen_knxt1.png | Pending | Next/back hitboxes align. |
| KNXT-4 help renders | 1024×1024 ref | Matches xen_knxt2.png | Pending | Start/back hitboxes align. |
| KNXT-4 renders | 1024×1024 ref | Matches xen_knxt4.png | Pending | Grid hitboxes align. |
| KNXT-4 complete renders | 1024×1536 ref | Matches xen_knxt3.png | Pending | Rematch/lobby hitboxes align. |
| Slot renders | 1115×2440 ref | Matches xen_slot.png | Blocked | Slot image missing. |
| Store renders | 1024×486 ref | Matches xen_store.png | Pending | Back hitbox works. |
| Hitbox alignment | Phone + tablet | Outlines match button bounds | Pending | Enable `?debugLayout=1`. |
| Cache freshness | Reinstall/run | No stale UI | Pending | Cache disabled and cleared. |
