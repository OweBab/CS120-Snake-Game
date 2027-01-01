# CS120 Snake Game

## Project Purpose
This is my CS 120 capstone project: a classic Snake game written in Java. The goal of this project is to practice core Java concepts like classes, methods, loops, conditionals, and basic graphics while building a small game in stages.

## Current Milestone (Initial Setup)
This first version is a simple starting point, not the finished game. It includes:
- A basic Java project structure (`src` folder)
- A game window
- A drawn game board with a starting snake
- Basic keyboard-controlled movement using the arrow keys

## Planned Features
- A playable snake controlled by arrow keys
- Food that appears randomly on the board
- Snake growth when food is collected
- Collision detection with walls and the snake itself
- A score counter and game-over screen
- A way to restart the game

## How to Compile and Run
From the project folder:

```bash
javac -d bin src/SnakeGame.java src/GamePanel.java
java -cp bin SnakeGame
```

## Controls
- Up Arrow: move up
- Down Arrow: move down
- Left Arrow: move left
- Right Arrow: move right

## Documentation
- `PROJECT_PROPOSAL.md` – project goal, scope, and planned milestones
- `DESIGN.md` – class responsibilities and planned design
- `DEVELOPMENT_LOG.md` – actual development progress and test results

## Notes
This project is being developed in small milestones. Each GitHub commit represents real progress on the game.
