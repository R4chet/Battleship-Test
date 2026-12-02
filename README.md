# Battleship Test
## Overview
Battleship-Test is based off of the original boardgame in real life called Battleship. The rules of the game are as such:
- You and your opponent must arrange your ships (5) in the positions you want
- You take turns guessing which space your opponent's ship are, attempting to sink it (You cannot see your opponent's board).
- The person who loses all their ships is the loses, leaving the remaining person the victor

The following are the features added that are not present in the original game:
- A scalable board (minimum size of 10-by-10, and maximum size of 100x100, though it's built for playing on the minimum)
- Three attack modes: Standard artillery (normal), Torpedoes (shoots from the bottom of the board to the top, damaging the first occupied square it contacts), and clusterbombs, which have a chance to inflict damage on ships present in a 3-by-3 area.
- Automatic ship assignment, places ships for you automatically.

## How to use
Run the game from the Game.java file.
At launch, it will ask you to pick a board size. 10 is recommended for the best gameplay.
All menus in the game are navigated by inputting the numbers associated with them, entering invalid inputs will only prompt you to try again.

During the board preparation phase, you may choose to either place your ships manually, or automatically. When placing them manually, you can choose to deploy them vertically, which will build the ships from top to bottom, starting at the coordinates you designated; deploying them horizontally will build the ships from left to right, starting at the coordinates you designated.

After placing them, the round will start on your turn, and an 'action menu' will appear. Navigate them like the rest of the menus. When no ships are remaining on either your or the computer's board, it will say that you win, or lose respectively.

## Symbols
In this program, the symbol '.' refers to unknown spaces, '#' are ship parts, visible only to you on your board, 'X' are ship parts which have been targeted and destroyed, and 'o' are empty spaces, with no ships, that have already been targeted before.
