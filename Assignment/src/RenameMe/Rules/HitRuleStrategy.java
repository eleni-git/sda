package RenameMe.Rules;

import RenameMe.Route.Position;
import java.util.Collection;


public interface HitRuleStrategy {
    Position resolve(Position current, Position target, Collection<Position> others);
}