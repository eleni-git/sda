package RenameMe.Rules;

import RenameMe.Route.Position;
import java.util.Collection;

//the player stays where where they are
public class ForfeitOnHitRuleStrategy implements HitRuleStrategy {
    @Override
    public Position resolve(Position current, Position target, Collection<Position> others) {
        return others.contains(target) ? current : target;
    }

    @Override
    public String toString() {
        return "Hit another player, you've forfeited a move";
    }
}