package RenameMe.Rules;

import RenameMe.Route.Position;
import java.util.Objects;

//Telelports platers that land on wormholes
public class TeleportOnWormholeRule implements WormholeRule {
    private final WormholeLayout layout;

    public TeleportOnWormholeRule(WormholeLayout layout) {
        this.layout = Objects.requireNonNull(layout, "layout");
    }

    @Override
    public Position apply(Position landed) {
        return layout.exitFrom(landed);
    }

    @Override
    public String toString() {
        return "Teleport through wormholes";
    }
}