package RenameMe.Route;

import RenameMe.Dice.DiceRoll;

public class BackwardRouteStrategy implements RouteStrategy{
    @Override
    public Position getInitialPosition(int maxBoardSize) {
        return new Position(maxBoardSize);
    }

    @Override
    public Position calculateNextPosition(Position currentPosition, DiceRoll roll, int maxBoardSize) {
        int newPos = currentPosition.getValue() - roll.getValue();
        if (newPos < 1) {
            newPos = 1; // Bouncing back rule at the start
        }
        return new Position(newPos);
    }

    @Override
    public boolean hasReachedWinningPosition(Position position, int maxBoardSize) {
        return position.getValue() == 1; // Wins by reaching square 1
    }
}
