Pentris Game
Welcome to the Pentris game! This JavaFX application is a variant of the classic Tetris game, featuring naive gravity and cascade gravity. The game includes three bots (dummy bot, basic bot, improved bot) and allows human players to enjoy the challenge of placing pentomino pieces strategically on the board.

Getting Started
To run the Pentris game, follow these steps:

Set Up JavaFX:

Ensure that you have JavaFX installed on your system. You may need to configure the launch settings in your development environment to include the path to JavaFX.
Run Pentris:

Navigate to the Phase 2 folder and locate the Pentris.java class.
Run the Pentris.java file to start the Pentris game.
VM Args (Optional):

If required, add the necessary VM arguments to your development environment's launch configuration to specify the path to the JavaFX library.

Game Overview

Gravity Mechanics
The game features naive gravity, where pentomino pieces fall under the influence of gravity until they reach the bottom or collide with another piece. Additionally, cascade gravity is implemented, causing gaps to be filled after lines are cleared.

Players and Bots

Player:

Pentomino pieces are randomly chosen for the player.
The player loses when there is no valid position to place a piece on the board.

Dummy Bot:

The dummy bot selects a random position and places a pentomino piece on the board.

Basic Bot:

Rule-based bot that follows a specific sequence of pentomino pieces.
Can run indefinitely as it implements the best sequence.

Improved Bot:

Rule-based bot that evaluates functions such as aggregation height, holes, cleared lines, and average height.
Implements the best sequence for optimal performance, running indefinitely.

Genetic Algorithm
To find the best sequence for the improved bot, a genetic algorithm is employed. This involves playing thousands of individuals with random sequences and selecting the fittest based on the number of cleared lines.

Gameplay
Use arrow keys to move, shift to rotate and space to move all the way down the pentomino pieces.
The goal is to strategically place pieces to clear lines and prevent the board from filling up.


Happy playing!