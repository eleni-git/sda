package RenameMe.Route;

import RenameMe.Board.Board;
import RenameMe.Player.Colour;
import java.util.Map;

//To do: consider replacing with factory?
public final class StandardRoutes {

    private static final Map<Colour, RouteStrategy> STRATEGIES = Map.of(
            Colour.RED, new ForwardRouteStrategy(),
            Colour.BLUE, new RotatedRouteStrategy(),
            Colour.GREEN, new MirroredRouteStrategy(),
            Colour.YELLOW, new BackwardRouteStrategy());

    private StandardRoutes() {
    }

    public static Route routeFor(Colour colour, Board board) {
        RouteStrategy strategy = STRATEGIES.get(colour);
        if (strategy == null) {
            throw new IllegalArgumentException("No route defined for " + colour);
        }
        return strategy.buildRoute(board);
    }
}