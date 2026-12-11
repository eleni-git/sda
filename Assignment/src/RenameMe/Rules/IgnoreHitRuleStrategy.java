package RenameMe.Rules;

import RenameMe.Route.Position;
import java.util.Collection;

public class IgnoreHitRuleStrategy implements HitRuleStrategy {
    @Override
    public Position resolve(Position current, Position target, Collection<Position> others) {
        return target;
    }

    @Override
    public String toString() {
        return "Hits ignored";
    }
}