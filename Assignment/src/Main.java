import RenameMe.Dice.DiceRoll;
import RenameMe.Dice.RandomSingleDiceShaker;
import RenameMe.Dice.DiceShaker;
import RenameMe.Route.BackwardRouteStrategy;
import RenameMe.Route.ForwardRouteStrategy;
import RenameMe.Route.Position;
import RenameMe.Route.RouteStrategy;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        GameId gameId = new GameId("GAME-2026-001");
        int rows = 5;
        int cols = 5;
        int boardSize = rows * cols;
        int numPlayers = 2;
        String rulesUsed = "bouncing end, Hit and Wormhole";

        System.out.println("########################################");
        System.out.println("#         BOARD GAME SIMULATION        #");
        System.out.println("########################################");
        System.out.println("Game ID: " + gameId.getId());
        System.out.println("Board Size: " + boardSize + " squares");
        System.out.println("Number of Players: " + numPlayers);
        System.out.println("Game Rules: " + rulesUsed);
        System.out.println("########################################\n");

        DiceShaker diceShaker = new RandomSingleDiceShaker();
        Iterator<DiceRoll> diceIterator = diceShaker.iterator();

        RouteStrategy[] routes = {
                new ForwardRouteStrategy(),
                new BackwardRouteStrategy()
        };



        // Define wormholes
        List<Wormhole> wormholes = Arrays.asList(
                new Wormhole(10, 16, "Hit a wormhole forwards! Boosted to square 16"),
                new Wormhole(24, 18, "Hit a wormhole backwards! Sucked backward to square 18")
        );

        Position[] playerPositions = new Position[numPlayers];
        TurnCount[] playerTurns = new TurnCount[numPlayers];
        for (int i = 0; i < numPlayers; i++) {
            playerPositions[i] = new Position(1); //TO do: change this so blue forwards/ red back
            playerTurns[i] = new TurnCount();
        }

        int currentPlayer = 0;
        TurnCount totalTurnsAllPlayers = new TurnCount();

        while (true) { //look at compiler warning here - why always false?
            int playerDisplayNum = currentPlayer + 1;
            RouteStrategy route = routes[currentPlayer];
            Position posBefore = playerPositions[currentPlayer];

            DiceRoll roll = diceIterator.next();
            Position posAfter = route.calculateNextPosition(posBefore, roll, boardSize);

            // Move using RenameMe.Route.Position Value Object logic
            playerPositions[currentPlayer] = posAfter;

            // Check wormholes
            for (Wormhole wormhole : wormholes) {
                if (wormhole.appliesTo(posAfter)) {
                    posAfter = wormhole.apply();
                    System.out.println(wormhole.getDescription());
                }
            }

            // Hit another player rule -TO do: move this out
            for (int p = 0; p < numPlayers; p++) {
                if (p != currentPlayer && playerPositions[p].equals(posAfter)) {
                    playerPositions[p] = new Position(1);
                    System.out.println("Hit a player! Player " + (p + 1) + " was hit and sent back to square 1!");
                }
            }

            playerPositions[currentPlayer] = posAfter;
            playerTurns[currentPlayer] = playerTurns[currentPlayer].increment();
            totalTurnsAllPlayers = totalTurnsAllPlayers.increment();

            System.out.println("Current Player: Player " + playerDisplayNum);
            System.out.println("Dice Roll Value: " + roll);
            System.out.println("Position Before Turn: " + posBefore);
            System.out.println("Position After Turn:  " + posAfter);
            System.out.println("Turns taken by Player " + playerDisplayNum + " so far: " + playerTurns[currentPlayer]);
            System.out.println("----------------------------------------");

            if (posAfter.getValue() == boardSize) {
                System.out.println("\n########################################");
                System.out.println("#             GAME OVER                #");
                System.out.println("########################################");
                System.out.println("Winning Player: Player " + playerDisplayNum);
                System.out.println("Total Turns Taken By All Players: " + totalTurnsAllPlayers);
                System.out.println("########################################");
                break;
            }

            currentPlayer = (currentPlayer + 1) % numPlayers; //check if its more efficient to infinite loop?
        }
    }
}