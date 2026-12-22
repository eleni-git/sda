package RenameMe.Route;

import RenameMe.Board.Board;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class ForwardRouteStrategy implements RouteStrategy {
    @Override
    public Route buildRoute(Board board) {
        return new Route(board.getPositions());
    }
}