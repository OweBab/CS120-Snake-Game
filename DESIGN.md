# CS120 Snake Game – Design

## Overview
The game is a simple, grid-based Snake implemented with standard Java and Swing. The design keeps responsibilities small and clear so it is appropriate for CS 120 and easy to extend in milestones.

## Classes and Responsibilities

### `SnakeGame` (entry point)
- Creates the main `JFrame` window ("CS120 Snake Game").
- Sets basic window behavior (close operation, not resizable, pack, center on screen).
- Creates a `GamePanel`, adds it to the frame, shows the window, and requests focus for keyboard input.

### `GamePanel` (game logic and rendering)
Extends `JPanel` and implements `ActionListener` (Swing `Timer` ticks).

**Constants / board setup**
- `TILE_SIZE = 25`, `BOARD_COLUMNS = 20`, `BOARD_ROWS = 20` (500x500 pixel board).
- `TIMER_DELAY = 150` ms controls game speed.

**State (current baseline)**
- `snake` (`List<Point>`): snake segments in grid coordinates; index 0 is the head.
- `direction` (`String`): current movement direction (`UP`, `DOWN`, `LEFT`, `RIGHT`).
- `timer` (`Timer`): drives repeated movement/refresh.

**Key methods (current baseline)**
- `setupGame()` – initializes a 3-segment snake near the board center facing right.
- `moveSnake()` – computes the next head position based on `direction`; wraps around edges (baseline behavior; to be replaced by wall-collision game over in a later milestone); adds new head and removes tail to maintain length.
- `actionPerformed(ActionEvent)` – timer tick: moves the snake and repaints.
- `paintComponent(Graphics)` – draws the grid, snake, and instructions.
- `drawBoard(Graphics)` / `drawSnake(Graphics)` / `drawInstructions(Graphics)` – rendering helpers.
- `SnakeKeyAdapter` (inner class, extends `KeyAdapter`) – updates `direction` from arrow keys while preventing direct reversal.

## Planned Design Extensions (by milestone)
- **Food & growth (Stage 2):** add food position state, random spawn (not on snake), eat detection, and growth (do not remove tail on eat) plus respawn.
- **Collisions/score/game over (Stage 3):** add `running`/game-over state, wall and self-collision checks, score counter, and game-over rendering; stop timer/movement on game over.
- **Restart & polish (Stage 4):** reset method to reinitialize state, restart key handling, improved HUD/instructions.
- **Final (Stage 5):** bug fixes and documentation aligned with actual behavior.

## Data/Coordinate Model
- Board positions use grid coordinates (`Point` with `x` = column, `y` = row).
- Drawing converts grid coordinates to pixels by multiplying by `TILE_SIZE`.

## Notes
- Keep logic simple and readable; avoid advanced patterns not needed for CS 120.
- Changes are made incrementally per milestone and verified by compiling/running.
