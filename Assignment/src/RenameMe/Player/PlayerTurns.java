package RenameMe.Player;

import java.util.Iterator;
import java.util.List;

public final class PlayerTurns implements Iterable<Player> {
    private final List<Player> players;

    public PlayerTurns(List<Player> players) {
        if (players.isEmpty()) {
            throw new IllegalArgumentException("At least one player is required");
        }
        this.players = List.copyOf(players);
    }

    // A new iterator each call, so each pass starts again from the first player.
    @Override
    public Iterator<Player> iterator() {
        return new CyclicIterator();
    }

    private class CyclicIterator implements Iterator<Player> {
        private int index = 0;

        @Override
        public boolean hasNext() {
            return true;   //never runs out
        }

        @Override
        public Player next() {
            Player player = players.get(index);
            index = (index + 1) % players.size();
            return player;
        }
    }
}