import RenameMe.Board.Board;
import RenameMe.Bridge.ConsoleReportPrinter;
import RenameMe.Bridge.GameSummary;
import RenameMe.Bridge.MarkdownReportPrinter;
import RenameMe.Bridge.StatisticsReport;
import RenameMe.Game.GameFactory;
import RenameMe.Game.LargeGameFactory;
import RenameMe.Game.SmallGameFactory;
import RenameMe.Player.*;
import RenameMe.Dice.DiceRoll;
import RenameMe.Dice.RandomDoubleDiceShaker;
import RenameMe.Route.*;
import RenameMe.Rules.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        play(new GameId("GAME-001"), new SmallGameFactory());
        play(new GameId("GAME-002"), new LargeGameFactory());
    }
    //to do: how to make this replayable, reusable etc.
    private static void play(GameId gameId, GameFactory factory) {
        Board board = factory.createBoard();
        List<Player> players = factory.createPlayers();
        System.out.println("Setup: " + factory.name());
        List<Route> routes = players.stream().map(Player::route).toList();


        EndRuleStrategy endRule = new BounceOnEndRuleStrategy();
        HitRuleStrategy hitRule = new ForfeitOnHitRuleStrategy();
        WormholeLayout layout = new ConfiguredWormholeLayout(
                List.of(new Wormhole(new Position(4), new Position(9)),
                        new Wormhole(new Position(19), new Position(23))),
                board, routes);
        WormholeRule wormholeRule = new TeleportOnWormholeRule(layout);

        PlayerSelector selector = new ForwardPlayerSelector(players);
        Iterator<DiceRoll> dice = new RandomDoubleDiceShaker().iterator();
        TurnCount totalTurns = new TurnCount();
        List<DiceRoll> rolls = new ArrayList<>();

        System.out.println("########################################");
        System.out.println("#         BOARD GAME SIMULATION        #");
        System.out.println("########################################");
        System.out.println("Game ID: " + gameId.getId());
        System.out.println("Board: " + board);
        System.out.println("Number of Players: " + players.size());
        System.out.println("Game Rules: overshoot wins, hit sends home, wormholes"); //to do: pass in rules

        while (true) {
            Player player = selector.next();
            DiceRoll roll = dice.next();
            rolls.add(roll);
            Position before = player.position();

            Position after = endRule.move(player.route(), before, roll);

            Position landed = after;
            after = wormholeRule.apply(after);
            if (!after.equals(landed)) {
                System.out.println(player + " lands on " + landed + " and is teleported to " + after);
            }

            List<Position> others = players.stream()
                    .filter(p -> p != player)
                    .map(Player::position)
                    .toList();
            after = hitRule.resolve(before, after, others);

            player.moveTo(after);
            player.recordTurn();
            totalTurns = totalTurns.increment();
            System.out.println(player + " turn " + player.turns() + " rolls " + roll);
            System.out.println(player + " moves from " + before + " to " + after);
            System.out.println("----------------------------------------");

            if (player.hasWon()) {
                GameSummary summary = GameSummary.of(player, players, totalTurns, rolls);
                new StatisticsReport(new ConsoleReportPrinter(System.out)).print(summary);

                new StatisticsReport(new MarkdownReportPrinter(System.out)).print(summary); //temp - remove later?
                System.out.println();
                return;
            }

        }
    }
}