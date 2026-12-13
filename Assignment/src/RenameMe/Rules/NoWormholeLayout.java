package RenameMe.Rules;

import RenameMe.Route.Position;

// Stateless, no wormholes
public final class NoWormholeLayout implements WormholeLayout {
    public static final NoWormholeLayout INSTANCE = new NoWormholeLayout();

    private NoWormholeLayout() {
    }

    @Override
    public Position exitFrom(Position landing) {
        return landing;
    }
}