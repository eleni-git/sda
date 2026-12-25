import RenameMe.Board.Board;
import RenameMe.Bridge.ConsoleReportPrinter;
import RenameMe.Bridge.GameSummary;
import RenameMe.Bridge.StatisticsReport;
import RenameMe.Dice.DiceRoll;
import RenameMe.Dice.DiceShaker;
import RenameMe.Dice.FixedDiceShaker;
import RenameMe.Dice.RecordingDiceShakerDecorator;
import RenameMe.Game.GameConfiguration;
import RenameMe.Game.GameFactory;
import RenameMe.Player.Player;
import RenameMe.Player.PlayerTurns;
import RenameMe.Player.TurnCount;
import RenameMe.Route.Position;
import RenameMe.Rules.EndRuleStrategy;
import RenameMe.Rules.HitRuleStrategy;
import RenameMe.Rules.WormholeLayout;

import java.util.Iterator;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        play(new GameId("GAME-001"), GameConfiguration.basic());
        play(new GameId("GAME-002"), GameConfiguration.singleDie());
        play(new GameId("GAME-003"), GameConfiguration.exactEnd());
        play(new GameId("GAME-004"), GameConfiguration.hit());
        play(new GameId("GAME-005"), GameConfiguration.teleport());
        play(new GameId("GAME-006"), GameConfiguration.large());
       //fixed roll
        play(new GameId("GAME-007"), GameConfiguration.basic(), new FixedDiceShaker(12, 10, 12));
    }

    //dice comes from config
    private static void play(GameId gameId, GameConfiguration config) {
        play(gameId, config, config.diceConfig().factory().create());
    }

    //overload w dice passed in
    private static void play(GameId gameId, GameConfiguration config, DiceShaker source) {
        GameFactory factory = config.boardSize().factory();
        Board board = factory.createBoard();
        List<Player> players = factory.createPlayers();

        EndRuleStrategy endRule = config.endRule().strategy();
        HitRuleStrategy hitRule = config.hitRule().strategy();
        WormholeLayout wormholes = config.wormholeLayout();

        RecordingDiceShakerDecorator recorder = new RecordingDiceShakerDecorator(source);
        Iterator<DiceRoll> dice = recorder.iterator();
        TurnCount totalTurns = new TurnCount();

        System.out.println("########################################");
        System.out.println("#         BOARD GAME SIMULATION        #");
        System.out.println("########################################");
        System.out.println("Game ID: " + gameId.getId());
        System.out.println("Board: " + board);
        System.out.println("Number of Players: " + players.size());
        System.out.println("Game Rules: " + config.describe()); //to do: update thismethod as print layout looks strange
        System.out.println("########################################\n");

        for (Player player : new PlayerTurns(players)) {
            DiceRoll roll = dice.next();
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
                GameSummary summary = GameSummary.of(player, players, totalTurns, recorder.rolls());
                new StatisticsReport(new ConsoleReportPrinter(System.out)).print(summary);
                System.out.println();
                return;
            }
        }
    }
}