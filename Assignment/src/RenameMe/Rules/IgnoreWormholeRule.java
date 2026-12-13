package RenameMe.Rules;

import RenameMe.Route.Position;

//Ignore when player lands on wormhole
public class IgnoreWormholeRule implements WormholeRule {
    @Override
    public Position apply(Position landed) {
        return landed;
    }

    @Override
    public String toString() {
        return "Wormholes ignored";
    }
}