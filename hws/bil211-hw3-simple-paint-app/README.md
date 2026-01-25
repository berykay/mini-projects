# BIL211 Homework 3 - Simple Paint App (Java Swing)

## Project Overview
This project is a simple paint application built with Java Swing. You can select a drawing mode from the top panel, choose a color, and draw on the canvas using freehand lines, points, rectangles, and move rectangles.

## Features
- Freehand drawing: draw lines by dragging the mouse
- Point drawing: place small dots with a click
- Rectangle drawing: drag to define a rectangle area
- Rectangle move: click-drag in "Move" mode to reposition rectangles
- Color selection: black, green, blue

## Demo
<video controls width="600">
  <source src="demo.mp4" type="video/mp4" />
  Your browser does not support the video tag.
</video>

## Run
Requires Java 8+ (JDK).

```bash
javac Soru1.java
java Soru1
```

## File Structure
- `Soru1.java`: Entry point (main)
- `Paint.java`: Creates the JFrame and arranges panels
- `PaintPanel.java`: Top control panel (mode and color selection)
- `CizimPaneli.java`: Drawing canvas and mouse events
