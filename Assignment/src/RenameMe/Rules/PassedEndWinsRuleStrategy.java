package RenameMe.Rules;

import RenameMe.Dice.DiceRoll;
import RenameMe.Route.Position;
import RenameMe.Route.Route;

//landing on or beyond end wins
public class PassedEndWinsRuleStrategy implements EndRuleStrategy {
    @Override
    public Position move(Route route, Position current, DiceRoll roll) {
        int target = route.indexOf(current) + roll.getValue();
        return route.positionAt(Math.min(target, route.lastIndex()));
    }

    @Override
    public String toString() {
        return "Overshoot wins";
    }
}