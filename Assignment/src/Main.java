import RenameMe.Board.Board;
import RenameMe.Board.Colour;
import RenameMe.Dice.DiceRoll;
import RenameMe.Dice.RandomDoubleDiceShaker;
import RenameMe.Route.Position;
import RenameMe.Route.Route;
import RenameMe.Route.StandardRoutes;
import RenameMe.Rules.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        play(new GameId("GAME-001"), Board.SMALL,
                List.of(Colour.RED, Colour.BLUE));

        play(new GameId("GAME-002"), Board.LARGE,
                List.of(Colour.RED, Colour.BLUE, Colour.GREEN, Colour.YELLOW));
    }
    //to do: how to make this replayable, reusable etc. hsould main be factory/calling factories?
    private static void play(GameId gameId, Board board, List<Colour> players) {
        int numPlayers = players.size();

        System.out.println("########################################");
        System.out.println("#         BOARD GAME SIMULATION        #");
        System.out.println("########################################");
        System.out.println("Game ID: " + gameId.getId());
        System.out.println("Board: " + board);
        System.out.println("Number of Players: " + numPlayers);
        System.out.println("Game Rules: overshoot wins, hit sends home, wormholes");


        Route[] routes = new Route[numPlayers];
        for (int i = 0; i < numPlayers; i++) {
            routes[i] = StandardRoutes.routeFor(players.get(i), board);
            System.out.println(players.get(i) + " " + routes[i]);
        }
        System.out.println("########################################\n");

        Iterator<DiceRoll> dice = new RandomDoubleDiceShaker().iterator();

        WormholeLayout layout = new ConfiguredWormholeLayout(
                List.of(new Wormhole(new Position(4), new Position(9)),
                        new Wormhole(new Position(19), new Position(23))),
                board, Arrays.asList(routes));
        WormholeRule wormholeRule = new TeleportOnWormholeRule(layout);


        Position[] positions = new Position[numPlayers];
        TurnCount[] turns = new TurnCount[numPlayers];
        for (int i = 0; i < numPlayers; i++) {
            positions[i] = routes[i].home();
            turns[i] = new TurnCount();
        }

        int current = 0;
        TurnCount totalTurns = new TurnCount();

        EndRuleStrategy endRuleStrategy = new BounceOnEndRuleStrategy(); //change teh rules on how game ends
        HitRuleStrategy hitRule = new ForfeitOnHitRuleStrategy(); //change what happens when players hit each other

        while (true) {
            Colour colour = players.get(current);
            Route route = routes[current];
            Position before = positions[current];

            DiceRoll roll = dice.next();
            Position after = endRuleStrategy.move(route, before, roll);
            Position landed = after;
            after = wormholeRule.apply(after);
            if (!after.equals(landed)) {
                System.out.println(colour + " lands on " + landed + " and is teleported to " + after);
            }
            // hit check - add wormholes before(?) this so final square is checked for hit
            List<Position> others = new ArrayList<>();
            for (int p = 0; p < numPlayers; p++) {
                if (p != current) {
                    others.add(positions[p]);
                }
            }
            after = hitRule.resolve(before, after, others);



            positions[current] = after;
            turns[current] = turns[current].increment();
            totalTurns = totalTurns.increment();

            System.out.println(colour + " turn " + turns[current] + " rolls " + roll);
            System.out.println(colour + " moves from " + before + " to " + after);
            System.out.println("----------------------------------------");

            if (after.equals(route.end())) {
                System.out.println("\n########################################");
                System.out.println("#             GAME OVER                #");
                System.out.println("########################################");
                System.out.println(colour + " wins in " + turns[current] + " turns.");
                System.out.println("Total turns: " + totalTurns);
                System.out.println("########################################\n");
                return;
            }

            current = (current + 1) % numPlayers;
        }
    }
}