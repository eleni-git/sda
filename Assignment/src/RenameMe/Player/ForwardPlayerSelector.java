package RenameMe.Player;

import java.util.List;

public class ForwardPlayerSelector implements PlayerSelector {
    private final List<Player> players;
    private int index = 0;

    public ForwardPlayerSelector(List<Player> players) {
        if (players.isEmpty()) {
            throw new IllegalArgumentException("At least one player is required");
        }
        this.players = List.copyOf(players);
    }

    @Override
    public Player next() {
        Player player = players.get(index);
        index = (index + 1) % players.size();
        return player;
    }
}