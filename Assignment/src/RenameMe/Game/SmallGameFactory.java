package RenameMe.Game;

import RenameMe.Board.Board;
import RenameMe.Player.Colour;
import RenameMe.Player.Player;
import RenameMe.Route.BackwardRouteStrategy;
import RenameMe.Route.ForwardRouteStrategy;
import RenameMe.Route.RotatedRouteStrategy;

import java.util.List;

// 5x5 board with two players
public class SmallGameFactory extends AbstractGameFactory {
    @Override
    public Board doCreateBoard() {
        return Board.SMALL;
    }

    @Override
    public List<Player> doCreatePlayers() {
        return List.of(
                new Player(Colour.RED, new ForwardRouteStrategy().buildRoute(Board.SMALL)),
                new Player(Colour.BLUE, new BackwardRouteStrategy().buildRoute(Board.SMALL)));
    }
}