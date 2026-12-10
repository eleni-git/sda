package RenameMe.Route;

import RenameMe.Board.Board;

/** Strategy: how one colour walks round a board. */
public interface RouteStrategy {
    Route buildRoute(Board board);
}