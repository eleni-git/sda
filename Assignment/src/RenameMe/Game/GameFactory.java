package RenameMe.Game;

import RenameMe.Board.Board;
import RenameMe.Player.Player;
import java.util.List;

// Abstract Factory: creates a board and the players that belong on it.
public interface GameFactory {
    Board createBoard();

    List<Player> createPlayers();

}