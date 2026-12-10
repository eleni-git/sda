package RenameMe.Route;

import RenameMe.Board.Board;
import java.util.List;

public class RotatedRouteStrategy implements RouteStrategy {
    @Override
    public Route buildRoute(Board board) {
        int lastRow = board.getRows() - 1;
        int lastColumn = board.getColumns() - 1;
        List<Position> walk = board.getPositions().stream()
                .map(p -> board.positionAt(lastRow - board.rowOf(p), lastColumn - board.columnOf(p)))
                .toList();
        return new Route(walk);
    }
}