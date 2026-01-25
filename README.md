# BIL211 Homework 1 - Simple Console-Based Game & File I/O

This repository contains a Java assignment with two parts.

## Contents

### Question 1 - Turn-based strategy game (CLI)
- A simple console-based game.
- Players produce resources, build structures, train units, and attack.
- Resources: gold, stone, wood.
- Production buildings: Gold Mine, Stone Quarry, Wood Production.
- Defense buildings: Tower, Castle.
- Unit types: Infantry, Archer, Cavalry.
- The game ends when the opponent's health reaches 0.
- Save/load: game state can be saved as text (.txt) or binary (.bil211).

Initial values (Oyuncu.java):
- Health: 100
- Gold: 1, Stone: 5, Wood: 10
- Starts with 1 of each production building (gold/stone/wood)

Menu actions (Soru1):
- 0: Pass
- 1: Build gold mine
- 2: Build stone quarry
- 3: Build wood production
- 4: Build tower
- 5: Build castle
- 6: Train infantry
- 7: Train archer
- 8: Train cavalry
- 9: Attack
- m: Save game as .txt
- b: Save game as .bil211

### Question 2 - File transformations (RandomAccessFile)
- S mode: Packs a digit string from input file into a binary file (two digits -> one byte).
- A mode: Unpacks the binary file back into a digit string.
- R mode: Replaces a specific digit with another digit inside the binary file.

## Build & Run

No packages are used; all classes are in the same directory.

Compile:
```bash
javac *.java
```

Run Question 1:
```bash
java Soru1
```
Load a save file:
```bash
java Soru1 save.txt
java Soru1 save.bil211
```
Run with a predefined move sequence:
```bash
java Soru1 123890
```

Run Question 2:
```bash
java Soru2 S input.txt output.bin
java Soru2 A output.bin output.txt
java Soru2 R output.bin 3 7
```

## Notes
- Save commands automatically append extensions (.txt / .bil211).
- For S mode, the input file must contain only digits and have even length.