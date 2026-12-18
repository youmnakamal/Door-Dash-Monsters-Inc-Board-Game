# Door Dash: Scare vs Laugh Touchdown

A two-player board game written in Java with a JavaFX interface, made by our team for the Computer Programming Lab course at the German University in Cairo. The theme is the Monsters, Inc. factory floor. Two monsters race across a 10x10 board while collecting energy from doors, cards and each other, and the first one to reach the last cell with enough energy wins.

## The game

One player picks a side, Scarer or Laugher, and the other player gets the opposite side. Each side gets a random monster from `monsters.csv`, and the remaining six monsters are stationed on the board. Both players share one screen and take turns on the same roll button.

On your turn you can first use your monster's powerup, which costs 500 energy, and then you roll a die and move forward. The board is a snake of 100 cells, numbered from 0 to 99, and the win condition is landing on cell 99 with at least 1000 energy. Positions wrap around with modulo 100, so overshooting the end sends you back to the start of the board. You are not allowed to land on the opponent's cell, so that move is cancelled and you stay where you were.

The cells:

Door cells fill every odd position. A door has a role and an energy value. If your role matches the door you gain that energy, and so do the monsters of your side that are stationed on the board. If it doesn't match, you lose that energy. A door only works once.

Monster cells hold the stationed monsters. Landing on one from your own side activates your powerup for free. Landing on one from the other side swaps energy with it, but only if you have more energy than it does.

Card cells draw a card from the deck.

Conveyor belts push you forward by a fixed amount. Contamination socks push you back and cost 100 energy.

The cards are Swapper (swap positions with the opponent if you are behind), Shield (blocks the next energy loss), Energy Steal (take 50 or 100 energy from the opponent), Start Over (send yourself or the opponent back to cell 0) and Confusion (both players swap roles for a few turns). Every card has a rarity, and the deck is built by putting that many copies of the card in and shuffling. When the deck runs out it is rebuilt and reshuffled.

The four monster types behave differently. A Dynamo doubles every energy change it gets and its powerup freezes the opponent for a turn. A Dasher moves at double speed, and its powerup gives triple speed for three turns. A Multitasker moves at half speed and gets a bonus of 200 energy whenever its energy changes, and its powerup gives normal speed for two turns. A Schemer gets a bonus of 10 energy whenever its energy changes, and its powerup steals 10 energy from the opponent and from every stationed monster.

## How it is built

The project is split into two packages. `game.engine` has the game logic with no GUI code in it. `game.gui` has the JavaFX views and controllers.

In the engine, `Monster` is an abstract class with four subclasses (`Dynamo`, `Dasher`, `MultiTasker`, `Schemer`). Each one overrides `executePowerupEffect`, and some override how energy or movement works. `Card` is also abstract with five subclasses that each implement their own `performAction`. Cells follow a hierarchy too: `Cell` is the base class, and `DoorCell`, `MonsterCell`, `CardCell` and the transport cells (`ConveyorBelt` and `ContaminationSock`) override `onLand`, which decides what happens when a monster lands on them. A small interface called `CanisterModifier` is shared by every class that changes energy. Monsters implement `Comparable` so they can be compared by board position, which the Swapper card uses.

`Game` ties it together. It picks the two monsters, creates the `Board`, rolls the dice, handles turns and checks the win condition. `Board` builds the 100 cells, keeps the card deck, and moves monsters.

All the game data comes from three CSV files in the project folder: `monsters.csv`, `cards.csv` and `cells.csv`. `DataLoader` reads them and builds the objects, and throws a custom `InvalidCSVFormat` exception when a line is wrong. The game actions have their own exceptions as well: `InvalidMoveException`, `OutOfEnergyException` and `InvalidTurnException`.

The GUI follows a model, view, controller split. There is a start screen where you pick your side and read the instructions, the game screen, and a win screen that shows the winner and both final energies. The game screen has the board (`BoardView`), a panel with the stats of each monster, a roll button with an animated die, the powerup button, a popup that shows each drawn card, and a log panel that writes down what happened each turn (rolls, moves, energy changes, shields blocking). The board animates monsters moving cell by cell, and there are small effects for things like invalid moves. Background music loops during the game and the dice and powerup buttons have sound effects.

## Running it

The `images` folder has everything the game loads: a picture for each monster, the cell pictures, the two sound effects (`roll.wav` and `powerup.wav`) and the theme song. Images and sounds are loaded from the classpath, so the `images` folder has to be set as a source folder or added to the classpath.

The project was made in Eclipse with Java 8, which includes JavaFX. With a newer Java you need to download the JavaFX SDK and add its `javafx.controls` and `javafx.media` modules. The game has to be started from the project folder because the CSV files are read from there. The main class is `game.gui.app.GameApp`.

On Mac or Linux it can also be run from the terminal. Replace the path with the `lib` folder of your JavaFX SDK:

```
javac --module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.media -d bin $(find src -name "*.java")
java --module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.media -cp bin:images game.gui.app.GameApp
```

## Credits

The character artwork and the theme song belong to Disney and Pixar (Monsters, Inc.). They are used here only for a university project, and this project is not affiliated with or endorsed by Disney or Pixar. If the owners want them removed, they will be taken down.

## Notes

The course test files are not included in the repository.

## Authors

Team project by Youmna Mahmoud and teammates.
