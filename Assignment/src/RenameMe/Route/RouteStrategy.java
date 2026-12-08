package RenameMe.Route;

import RenameMe.Dice.DiceRoll;

public interface RouteStrategy {
    Position getInitialPosition(int maxBoardSize);
    Position calculateNextPosition(Position currentPosition, DiceRoll roll, int maxBoardSize);
    boolean hasReachedWinningPosition(Position position, int maxBoardSize);
}
