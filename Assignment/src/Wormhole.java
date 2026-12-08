import RenameMe.Route.Position;

public class Wormhole {
    private final int sourcePosition;
    private final int targetPosition;
    private final String description;

    public Wormhole(int sourcePosition, int targetPosition, String description) {
        this.sourcePosition = sourcePosition;
        this.targetPosition = targetPosition;
        this.description = description;
    }

    public boolean appliesTo(Position position) {
        return position.getValue() == sourcePosition;
    }

    public Position apply() {
        return new Position(targetPosition);
    }

    public String getDescription() {
        return description;
    }
}