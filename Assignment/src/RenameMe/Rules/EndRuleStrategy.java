package RenameMe.Rules;

import RenameMe.Dice.DiceRoll;
import RenameMe.Route.Position;
import RenameMe.Route.Route;

public interface EndRuleStrategy {
    Position move(Route route, Position current, DiceRoll roll);
}