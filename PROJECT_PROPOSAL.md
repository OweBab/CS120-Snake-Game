# CS120 Snake Game – Project Proposal

## Project Goal
Build a classic Snake game in Java as a CS 120 capstone project. The project demonstrates core Java skills (classes, methods, loops, conditionals, collections, and basic GUI programming with Swing) while developing a small, playable game in incremental milestones.

## Project Scope
**In scope (planned):**
- A Swing game window and grid-based game board
- Keyboard-controlled snake movement (arrow keys)
- Random food spawning and snake growth when food is eaten
- Collision detection (wall and self-collision) with game-over state
- Score tracking and on-screen display
- Restart after game over
- Clear instructions and simple, readable interface
- Basic documentation and a development log

**Out of scope (not planned):**
- Advanced frameworks or external libraries beyond standard Java/Swing
- Sound, images/sprites, or complex animations
- High-score persistence, levels, or multiplayer

## Current Baseline (verified Dec 31, 2026)
The repository currently contains a working initial milestone:
- `SnakeGame.java` – program entry point; creates the JFrame and adds the game panel.
- `GamePanel.java` – draws a 20x20 grid board and a 3-segment snake, handles arrow-key input, and moves the snake on a Swing `Timer` (150 ms). In this baseline the snake wraps around board edges (wall collision is not implemented yet).
- `README.md` – basic project description and run instructions.

Baseline verification (Dec 31, 2026): `javac -d bin src/SnakeGame.java src/GamePanel.java` compiled successfully (exit code 0). A brief smoke run (`java -cp bin SnakeGame`) launched the window and remained running until stopped (no immediate crash).

## Planned Milestones
1. **Dec 31, 2026 – Baseline verification & documentation:** Inspect/verify the initial implementation and establish proposal/design documentation and the development log.
2. **Jan 1, 2027 – Food & growth:** Random food spawning (not on the snake), food collection, snake growth, and new food after eating.
3. **Jan 2, 2027 – Collisions, score & game over:** Wall and self-collision detection, scoring, and a clear game-over state/display.
4. **Jan 3, 2027 – Restart & polish:** Restart mechanism, improved on-screen instructions/HUD, and interface polish/bug fixes.
5. **Jan 4, 2027 – Final testing & documentation:** End-to-end testing, bug fixes, and documentation finalized to match the actual game.

## How to Compile and Run
From the project folder:
```bash
javac -d bin src/SnakeGame.java src/GamePanel.java
java -cp bin SnakeGame
```

## Controls (current)
- Up Arrow: move up
- Down Arrow: move down
- Left Arrow: move left
- Right Arrow: move right
(Planned: restart key after game over.)
