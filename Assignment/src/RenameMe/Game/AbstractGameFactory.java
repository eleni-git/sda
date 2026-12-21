package RenameMe.Game;

import RenameMe.Board.Board;
import RenameMe.Route.Position;
import RenameMe.Player.Player;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


public abstract class AbstractGameFactory implements GameFactory {

    @Override
    public final Board createBoard() {
        return doCreateBoard();
    }

    @Override
    public final List<Player> createPlayers() {
        List<Player> players = doCreatePlayers();
        onAfterCreatePlayers(doCreateBoard(), players);
        return players;
    }

    protected abstract Board doCreateBoard();

    protected abstract List<Player> doCreatePlayers();

    protected void onAfterCreatePlayers(Board board, List<Player> players) {
        Set<Position> homes = new HashSet<>();
        for (Player player : players) {
            if (player.route().length() != board.getSize()) {
                throw new IllegalStateException(player + " has a route that doesn't fit " + board);
            }
            if (!homes.add(player.route().home())) {
                throw new IllegalStateException("Two players share Home " + player.route().home());
            }
        }
    }
}
