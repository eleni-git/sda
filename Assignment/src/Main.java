import RenameMe.Board.Board;
import RenameMe.Bridge.ConsoleReportPrinter;
import RenameMe.Bridge.GameSummary;
import RenameMe.Bridge.MarkdownReportPrinter;
import RenameMe.Bridge.StatisticsReport;
import RenameMe.Dice.DiceShaker;
import RenameMe.Dice.FixedDiceShaker;
import RenameMe.Game.GameConfiguration;
import RenameMe.Game.GameFactory;
import RenameMe.Player.*;
import RenameMe.Dice.DiceRoll;
import RenameMe.Dice.RandomDoubleDiceShaker;
import RenameMe.Route.Position;
import RenameMe.Rules.*;


import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        play(new GameId("GAME-001"), GameConfiguration.basic(), new RandomDoubleDiceShaker());
        play(new GameId("GAME-002"), GameConfiguration.exactEnd(), new RandomDoubleDiceShaker());
        play(new GameId("GAME-003"), GameConfiguration.hit(), new RandomDoubleDiceShaker());
        play(new GameId("GAME-004"), GameConfiguration.teleport(), new RandomDoubleDiceShaker());
        play(new GameId("GAME-005"), GameConfiguration.large(), new RandomDoubleDiceShaker());

        play(new GameId("GAME-006"), GameConfiguration.basic(), new FixedDiceShaker(12, 10, 12));
    }
    //to do: how to make this replayable, reusable etc.
    private static void play(GameId gameId, GameConfiguration config, DiceShaker shaker) {
        GameFactory factory = config.boardSize().factory();
        Board board = factory.createBoard();
        List<Player> players = factory.createPlayers();

        EndRuleStrategy endRule = config.endRule().strategy();
        HitRuleStrategy hitRule = config.hitRule().strategy();
        WormholeLayout wormholes = config.wormholeLayout();
        Iterator<DiceRoll> dice = shaker.iterator();

        System.out.println("Game Rules: " + config.describe());

        TurnCount totalTurns = new TurnCount();
        List<DiceRoll> rolls = new ArrayList<>();

        System.out.println("########################################");
        System.out.println("#         BOARD GAME SIMULATION        #");
        System.out.println("########################################");
        System.out.println("Game ID: " + gameId.getId());
        System.out.println("Game Rules: " + config.describe());

        for (Player player : new PlayerTurns(players)) {

            DiceRoll roll = dice.next();
            rolls.add(roll);
            Position before = player.position();

            Position after = endRule.move(player.route(), before, roll);

            Position landed = after;
            after = wormholes.exitFrom(after);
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