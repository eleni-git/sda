package RenameMe.Bridge;


import RenameMe.Dice.DiceRoll;
import RenameMe.Player.Colour;
import RenameMe.Player.Player;
import RenameMe.Player.TurnCount;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// Immutable result of a finished game.
public record GameSummary(
        Colour winner,
        TurnCount totalTurns,
        Map<Colour, TurnCount> turnsPerPlayer,
        List<DiceRoll> rolls) {

    public GameSummary {
        if (rolls.isEmpty()) {
            throw new IllegalArgumentException("A finished game has at least one roll");
        }
        turnsPerPlayer = Collections.unmodifiableMap(new LinkedHashMap<>(turnsPerPlayer));
        rolls = List.copyOf(rolls);
    }

    public static GameSummary of(Player winner, List<Player> players, TurnCount total,
                                 List<DiceRoll> rolls) {
        Map<Colour, TurnCount> turns = new LinkedHashMap<>();
        players.forEach(p -> turns.put(p.colour(), p.turns()));
        return new GameSummary(winner.colour(), total, turns, rolls);
    }
}