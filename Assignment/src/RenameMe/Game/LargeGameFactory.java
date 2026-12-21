package RenameMe.Game;

import RenameMe.Board.Board;
import RenameMe.Player.Colour;
import RenameMe.Player.Player;
import RenameMe.Route.BackwardRouteStrategy;
import RenameMe.Route.ForwardRouteStrategy;
import RenameMe.Route.MirroredRouteStrategy;
import RenameMe.Route.RotatedRouteStrategy;

import java.util.List;

// Large 6x6 board with four players
public class LargeGameFactory extends AbstractGameFactory {
    @Override
    public Board doCreateBoard() {
        return Board.LARGE;
    }

    @Override
    public List<Player> doCreatePlayers() {
        return List.of(
                new Player(Colour.RED, new ForwardRouteStrategy().buildRoute(Board.LARGE)),
                new Player(Colour.BLUE, new RotatedRouteStrategy().buildRoute(Board.LARGE)),
                new Player(Colour.GREEN, new MirroredRouteStrategy().buildRoute(Board.LARGE)),
                new Player(Colour.YELLOW, new BackwardRouteStrategy().buildRoute(Board.LARGE)));
    }

}