package RenameMe.Game;

import RenameMe.Dice.DiceConfig;
import RenameMe.Route.Position;
import RenameMe.Rules.ConfiguredWormholeLayout;
import RenameMe.Rules.EndRuleType;
import RenameMe.Rules.HitRuleType;
import RenameMe.Rules.NoWormholeLayout;
import RenameMe.Rules.Wormhole;
import RenameMe.Rules.WormholeLayout;
import RenameMe.Player.Player;
import java.util.List;
import java.util.Objects;

public record GameConfiguration(
        BoardSize boardSize,
        DiceConfig diceConfig,
        EndRuleType endRule,
        HitRuleType hitRule,
        List<Wormhole> wormholes) {

    public GameConfiguration {
        Objects.requireNonNull(boardSize, "boardSize");
        Objects.requireNonNull(diceConfig, "diceConfig");
        Objects.requireNonNull(endRule, "endRule");
        Objects.requireNonNull(hitRule, "hitRule");
        wormholes = List.copyOf(wormholes);
        buildLayout(boardSize, wormholes);
    }


    public static GameConfiguration basic() {
        return new GameConfiguration(
                BoardSize.SMALL,DiceConfig.TWO, EndRuleType.OVERSHOOT_WINS, HitRuleType.IGNORE, List.of());
    }

    public static GameConfiguration exactEnd() {
        return basic().withEndRule(EndRuleType.EXACT_END_BOUNCE);
    }

    public static GameConfiguration singleDie() {
        return basic().withDiceConfig(DiceConfig.ONE);
    }

    public static GameConfiguration hit() {
        return basic().withHitRule(HitRuleType.FORFEIT);
    }

    public static GameConfiguration teleport() {
        return basic().withWormholes(demoWormholes());
    }

    public static GameConfiguration large() {
        return basic().withBoardSize(BoardSize.LARGE);
    }

    private static List<Wormhole> demoWormholes() {
        return List.of(
                new Wormhole(new Position(4), new Position(9)),
                new Wormhole(new Position(19), new Position(23)));
    }

    public GameConfiguration withDiceConfig(DiceConfig value) {   // ADDED
        return new GameConfiguration(boardSize, value, endRule, hitRule, wormholes);
    }

    public GameConfiguration withBoardSize(BoardSize value) {
        return new GameConfiguration(value, diceConfig, endRule, hitRule, wormholes);
    }

    public GameConfiguration withEndRule(EndRuleType value) {
        return new GameConfiguration(boardSize,diceConfig, value, hitRule, wormholes);
    }

    public GameConfiguration withHitRule(HitRuleType value) {
        return new GameConfiguration(boardSize,diceConfig, endRule, value, wormholes);
    }

    public GameConfiguration withWormholes(List<Wormhole> value) {
        return new GameConfiguration(boardSize,diceConfig, endRule, hitRule, value);
    }

    public WormholeLayout wormholeLayout() {
        return buildLayout(boardSize, wormholes);
    }

    private static WormholeLayout buildLayout(BoardSize boardSize, List<Wormhole> wormholes) {
        if (wormholes.isEmpty()) {
            return NoWormholeLayout.INSTANCE;
        }
        GameFactory factory = boardSize.factory();
        return new ConfiguredWormholeLayout(
                wormholes,
                factory.createBoard(),
                factory.createPlayers().stream().map(Player::route).toList());
    }

    public String describe() {
        return boardSize + " board, " + endRule.strategy() + ", " + hitRule.strategy()
                + ", " + wormholeLayout();
    }
}