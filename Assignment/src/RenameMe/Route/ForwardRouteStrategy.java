package RenameMe.Route;

import RenameMe.Dice.DiceRoll;

public class ForwardRouteStrategy implements RouteStrategy{
    @Override
    public Position getInitialPosition(int maxBoardSize) {
        return new Position(1);
    }

    @Override
    public Position calculateNextPosition(Position currentPosition, DiceRoll roll, int maxBoardSize) {
        int newPos = currentPosition.getValue() + roll.getValue();
        if (newPos > maxBoardSize) {
            newPos = maxBoardSize; // land on end rule hhere -> maybe refactor out?
        }
        return new Position(newPos);
    }

    @Override
    public boolean hasReachedWinningPosition(Position position, int maxBoardSize) {
        return position.getValue() == maxBoardSize;
    }
}
