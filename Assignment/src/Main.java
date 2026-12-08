import RenameMe.Board.Board;
import RenameMe.Board.Colour;
import RenameMe.Dice.DiceRoll;
import RenameMe.Dice.DiceShaker;
import RenameMe.Dice.RandomDoubleDiceShaker;
import RenameMe.Route.Position;
import RenameMe.Route.Route;
import RenameMe.Route.StandardRoutes;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        GameId gameId = new GameId("GAME-2026-001");

        Board board = Board.SMALL;
        List<Colour> players = List.of(Colour.RED, Colour.BLUE);
        // Board board = Board.LARGE;
        // List<Colour> players = List.of(Colour.RED, Colour.BLUE, Colour.GREEN, Colour.YELLOW);

        int numPlayers = players.size();
        String rulesUsed = "overshoot wins, Hit, Wormhole";

        System.out.println("########################################");
        System.out.println("#         BOARD GAME SIMULATION        #");
        System.out.println("########################################");
        System.out.println("Game ID: " + gameId.getId());
        System.out.println("Board: " + board);
        System.out.println("Number of Players: " + numPlayers);
        System.out.println("Game Rules: " + rulesUsed);

        Route[] routes = new Route[numPlayers];
        for (int i = 0; i < numPlayers; i++) {
            routes[i] = StandardRoutes.routeFor(players.get(i), board);
            System.out.println(players.get(i) + " " + routes[i]);
        }
        System.out.println("########################################\n");

        // Use new FixedDiceShaker(12, 10, 12) to check Appendix example 1
        DiceShaker diceShaker = new RandomDoubleDiceShaker();
        Iterator<DiceRoll> diceIterator = diceShaker.iterator();

        List<Wormhole> wormholes = Arrays.asList(
                new Wormhole(10, 16, "Hit a wormhole forwards! Boosted to square 16"),
                new Wormhole(24, 18, "Hit a wormhole backwards! Sucked backward to square 18")
        );

        Position[] playerPositions = new Position[numPlayers];
        TurnCount[] playerTurns = new TurnCount[numPlayers];
        for (int i = 0; i < numPlayers; i++) {
            playerPositions[i] = routes[i].home();
            playerTurns[i] = new TurnCount();
        }

        int currentPlayer = 0;
        TurnCount totalTurns = new TurnCount();

        while (true) {
            Colour colour = players.get(currentPlayer);
            Route route = routes[currentPlayer];
            Position posBefore = playerPositions[currentPlayer];

            DiceRoll roll = diceIterator.next();
            Position posAfter = route.advance(posBefore, roll);

            for (Wormhole wormhole : wormholes) {
                if (wormhole.appliesTo(posAfter)) {
                    posAfter = wormhole.apply();
                    System.out.println(wormhole.getDescription());
                    break; // one teleport per move
                }
            }

            // TODO (week3/hit-rule): move into a HitRule strategy
            for (int p = 0; p < numPlayers; p++) {
                if (p != currentPlayer && playerPositions[p].equals(posAfter)) {
                    playerPositions[p] = routes[p].home();
                    System.out.println("Hit! " + players.get(p) + " sent back to Home.");
                }
            }

            playerPositions[currentPlayer] = posAfter;
            playerTurns[currentPlayer] = playerTurns[currentPlayer].increment();
            totalTurns = totalTurns.increment();

            System.out.println(colour + " turn " + playerTurns[currentPlayer] + " rolls " + roll);
            System.out.println(colour + " moves from " + posBefore + " to " + posAfter);
            System.out.println("----------------------------------------");

            if (posAfter.equals(route.end())) {
                System.out.println("\n########################################");
                System.out.println("#             GAME OVER                #");
                System.out.println("########################################");
                System.out.println(colour + " wins in " + playerTurns[currentPlayer] + " turns.");
                System.out.println("Total turns: " + totalTurns);
                System.out.println("########################################");
                break;
            }

            currentPlayer = (currentPlayer + 1) % numPlayers;
        }
    }
}