# Blocks‑Per‑Second Display (Fabric Mod)
A lightweight Fabric mod that tracks how many blocks a player places or breaks per second, then displays the value as a movable HUD overlay. Includes smoothing logic for stable readings, a draggable HUD editor, and toggleable visibility.

## Features
- Tracks **blocks placed per second (BPPS)**  
- Tracks **blocks broken per second (BBPS)**  
- Smooths readings using exponential averaging  
- HUD overlay showing live blocks‑per‑second  
- HUD can be **dragged** anywhere on screen  
- Keybinds:
  - **H** → Open HUD position editor  
  - **P** → Toggle HUD visibility  
- Fully client‑side display  
- Fabric API event listeners for block interactions  

---

## How It Works

### Block Tracking
Two listeners record block interactions:

#### **BlockBreakListener**
- Hooks into `PlayerBlockBreakEvents.AFTER`
- Increments:
  - `blocksBroken`
  - `blocksBrokenThisSecond`

#### **BlockPlaceListener**
- Hooks into `UseBlockCallback.EVENT`
- Checks if the held item is a `BlockItem`
- Increments:
  - `blocksPlaced`
  - `blocksPlacedThisSecond`

These counters feed into the tick system.

---

### Tick Counter (20 ticks = 1 second)
`TickCounter` listens to `ClientTickEvents.END_CLIENT_TICK`:

Every second:
- Moves “this second” counts → “last second”
- Applies smoothing:
    `smooth = (previous * (1 - smoothing)) + (current * smoothing)`
- Resets per‑second counters

This produces stable values for the HUD:
- `smoothBPPS` → blocks placed per second  
- `smoothBBPS` → blocks broken per second  

Breaking blocks shows **negative** values to distinguish direction.

---

### 🔹 HUD Overlay
`HudOverlay` draws text each frame:
  `drawContext.drawText(client.textRenderer,blocksPersecond() + " Blocks/Second",HudConfig.hudX, HudConfig.hudY,color_value,true);`

HUD visibility is controlled by:
- `BpsHudClient.hudVisible`

---

### 🔹 HUD Position Editor
Press **H** to open a draggable HUD editor:

- Click inside the HUD box to begin dragging  
- Drag to reposition  
- Release mouse to stop  
- Position saved in `HudConfig.hudX` / `hudY`

The editor renders a preview of the HUD text while dragging.

---

## Main Project Structure
src/main/java/net/nevermore/bpshudmod/
  BlockBreakListener.java
  BlockPlaceListener.java
  BpsHudClient.java
  BpsHudMod.java
  BpsHudModDataGenerator.java
  HudConfig.java
  HudPositionScreen.java
  TickCounter.java

---

## Installation & Usage
1. Install **Fabric Loader**  
2. Install **Fabric API**  
3. Place the mod JAR into your `mods/` folder  
4. Launch Minecraft  
5. Press **H** to move the HUD  
6. Press **P** to hide/show the HUD  

---

## 📸 Example HUD Output
  12.45 Blocks/Second
Breaking blocks shows negative values:
  -8.33 Blocks/Second

---

## Technologies
- Fabric API  
- Minecraft ClientTickEvents  
- PlayerBlockBreakEvents  
- UseBlockCallback  
- Custom smoothing algorithm  
- Custom HUD rendering  
- Draggable GUI screen  

