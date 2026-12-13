package RenameMe.Rules;

import RenameMe.Dice.DiceRoll;
import RenameMe.Route.Position;
import RenameMe.Route.Route;

//Adds
public class BounceOnEndRuleStrategy implements EndRuleStrategy {
    @Override
    public Position move(Route route, Position current, DiceRoll roll) {
        int last = route.lastIndex();
        int target = route.indexOf(current) + roll.getValue();

        if (target > last) {
            int overshoot = target - last;
            target = last - overshoot;
        }
        return route.positionAt(target); //potential drawback if board/number of dice extended beyond spec - if overshoot too big might not go back
    }

    @Override
    public String toString() {
        return "Exact end (bounce)";
    }
}