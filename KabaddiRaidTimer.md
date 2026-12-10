# Kabaddi Raid Timer

A minimal single-file Java Swing desktop application that simulates a **30-second Kabaddi raid countdown** with live scoring for Raiders and Defenders.

---

## Features

| Feature | Details |
|---|---|
| **Countdown Timer** | 30-second raid countdown driven by `javax.swing.Timer` (1-second tick) |
| **Start Raid** | Begins the countdown; disabled while a raid is running |
| **Stop / Reset** | Stops the timer at any point and resets back to 30 seconds |
| **Raider Score** | `+1 Raider` button increments the raider's score |
| **Defender Score** | `+1 Defender` button increments the defender's score |
| **Visual Alerts** | Timer turns orange at ≤ 5 seconds; red when raid ends |

---

## File Structure

```
Kabaddi_Raid_Timer/
├── KabaddiRaidTimer.java   ← single source file (all logic + UI)
├── KabaddiRaidTimer.class  ← compiled bytecode (after javac)
└── KabaddiRaidTimer.md     ← this file
```

---

## Requirements

- **Java 8+** (JDK with `javac` and `java` on your PATH)

---

## Build & Run

```bash
# 1. Compile
javac KabaddiRaidTimer.java

# 2. Run
java KabaddiRaidTimer
```

The Swing window opens immediately — no arguments or config needed.

---

## How to Use

1. Click **▶ Start Raid** — the 30-second countdown begins.
2. Award points during the raid using **+1 Raider** or **+1 Defender**.
3. Timer turns **orange** in the last 5 seconds.
4. At **0** the status displays *"Raid Over!"* and Start becomes available again.
5. Click **■ Stop / Reset** at any time to abort and reset to 30.

---

## UI Layout

```
┌──────────────────────────────────────┐
│             30  (big red digit)      │  ← Timer Panel
│          Ready to Raid!              │
├──────────────────────────────────────┤
│   ▶ Start Raid  │  ■ Stop / Reset   │  ← Control Panel
├──────────────────────────────────────┤
│  Scoreboard                          │
│  Raider: 0      │  Defender: 0      │  ← Score Panel
│  +1 Raider      │  +1 Defender      │
└──────────────────────────────────────┘
```

---

## Code Overview

| Class / Member | Purpose |
|---|---|
| `KabaddiRaidTimer` | Extends `JFrame`; entire app in one class |
| `countdown` | `javax.swing.Timer` firing every 1 000 ms |
| `tick()` | Decrements `timeLeft`, updates label, stops at 0 |
| `startRaid()` | Guards against double-start, resets display, starts timer |
| `resetRaid()` | Stops timer, restores initial state |
| `main()` | Launches via `SwingUtilities.invokeLater` (EDT-safe) |

---

## License

Free to use, modify, and share for educational purposes.
