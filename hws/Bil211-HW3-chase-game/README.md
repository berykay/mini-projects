# BIL211 Homework 3 - Chase Game

Small Java Swing grid-chase game. You control a black square on a 500x500 board while four colored enemies move toward you. Your score is the time you survive.

## DEMO

![Demo](demo.gif)

## Controls
- Arrow keys to move one step (10 px) per key press.
- Enemies start moving after your first move.

## How to run
Requires JDK 8+ and no external libraries.

```bash
javac Soru1.java OyunPaneli.java
java Soru1
```

## Project layout
- `Soru1.java`: main entry point.
- `OyunPaneli.java`: game panel, player/enemy logic, and score panel.
- `Blue.java`, `Green.java`, `Red.java`, `Orange.java`, `Enemy.java`, `Player.java`, `GameObject.java`, `EndPanel.java`: legacy classes not used by the main entry point.

## Notes
- The game ends when any enemy reaches the player; the score is survival time in seconds.
