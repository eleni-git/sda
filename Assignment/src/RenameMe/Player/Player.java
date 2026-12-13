package RenameMe.Player;


import RenameMe.Route.Position;
import RenameMe.Route.Route;
import java.util.Objects;

//Player info: colour, route, current square and turns taken.
public final class Player {
    private final Colour colour;
    private final Route route;
    private Position position;
    private TurnCount turns = new TurnCount();

    public Player(Colour colour, Route route) {
        this.colour = Objects.requireNonNull(colour, "colour");
        this.route = Objects.requireNonNull(route, "route");
        this.position = route.home();
    }

    public Colour colour() {
        return colour;
    }

    public Route route() {
        return route;
    }

    public Position position() {
        return position;
    }

    public TurnCount turns() {
        return turns;
    }

    public void moveTo(Position newPosition) {
        this.position = Objects.requireNonNull(newPosition, "newPosition");
    }

    public void recordTurn() {
        turns = turns.increment();
    }

    public boolean hasWon() {
        return position.equals(route.end());
    }

    @Override
    public String toString() {
        return colour.toString();
    }
}