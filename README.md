# iti0301-2023



## Starting the program
Download the project and set it up.
The game runs on TalTech server.
Clients can be started from Clients desktop module. To begin a game, four players must join the lobby and click "Ready" button. Then the match will automatically begin.

## Overview
There are two types of players in this game: 3 survivors and 1 murderer. The movement of all players can be controlled using WASD keys. Collisions between walls and players are set. There is no player collision. Survivors can hide behind some objects, murderer does not fit to go behind most of the objects. To murder a survivor, the murderer has to press SPACE key.

## Objectives
Survivors have to collect all the CANDLES without getting murdered. If one survivor gets murdered, others can still collect the remaining CANDLES and win the game. The survivor that has collected the biggest number of CANDLES is followed by a ghost. The ghost can move through walls, and it can only murder the survivor with most CANDLES. If the survivor gets caught by a ghost, they get murdered and are out of the game. After that, the ghost starts following another survivor until there are no survivors left. When survivors collect all the CANDLES, the game ends, and they win.

Murderer has to murder all survivors before they pick up all the CANDLES. Murderer wins the game when there are no survivors left. Ghost helps murderer to catch all survivors. Murderer cannot see the CANDLES.

Both survivors and murderers lose when the time is up. One game session lasts 175 seconds.