package RenameMe.Rules;

import RenameMe.Board.Board;
import RenameMe.Route.Position;
import RenameMe.Route.Route;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

//Wormholes validated against the board and the players' routes.
public final class ConfiguredWormholeLayout implements WormholeLayout {
    private final Map<Position, Position> exits = new HashMap<>();

    public ConfiguredWormholeLayout(List<Wormhole> wormholes, Board board, Collection<Route> routes) {
        Set<Position> reserved = new HashSet<>();
        for (Route route : routes) {
            reserved.add(route.home());
            reserved.add(route.end());
        }
        for (Wormhole wormhole : wormholes) {
            for (Position end : List.of(wormhole.getFirst(), wormhole.getSecond())) {
                if (end.getValue() > board.getSize()) {
                    throw new IllegalArgumentException(end + " is not on the " + board.getName() + " board");
                }
                if (reserved.contains(end)) {
                    throw new IllegalArgumentException(end + " is a Home or End position");
                }
                if (exits.containsKey(end)) {
                    throw new IllegalArgumentException(end + " is already used by another wormhole");
                }
            }
            exits.put(wormhole.getFirst(), wormhole.getSecond());
            exits.put(wormhole.getSecond(), wormhole.getFirst());
        }
    }

    @Override
    public Position exitFrom(Position landing) {
        return exits.getOrDefault(landing, landing);
    }
}