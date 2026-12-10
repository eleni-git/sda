package RenameMe.Route;

import RenameMe.Board.Board;
import java.util.List;

public class MirroredRouteStrategy implements RouteStrategy {
    @Override
    public Route buildRoute(Board board) {
        int lastColumn = board.getColumns() - 1;
        List<Position> walk = board.getPositions().stream()
                .map(p -> board.positionAt(board.rowOf(p), lastColumn - board.columnOf(p)))
                .toList();
        return new Route(walk);
    }
}