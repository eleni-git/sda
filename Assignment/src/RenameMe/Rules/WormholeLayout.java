package RenameMe.Rules;

import RenameMe.Route.Position;

// The wormholes configured for a specific game
public interface WormholeLayout {
    Position exitFrom(Position landing);
}