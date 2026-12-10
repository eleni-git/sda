package RenameMe.Route;

import RenameMe.Dice.DiceRoll;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

/** Immutable ordered path of squares from Home to End. */
public final class Route {

    private final List<Position> positions;

    public Route(List<Position> positions) {
        if (positions.isEmpty()) {
            throw new IllegalArgumentException("A route needs at least one position");
        }
        if (new HashSet<>(positions).size() != positions.size()) {
            throw new IllegalArgumentException("A route cannot visit a position twice");
        }
        this.positions = List.copyOf(positions);
    }

    public Position home() {
        return positions.get(0);
    }

    public Position end() {
        return positions.get(lastIndex());
    }

    public int length() {
        return positions.size();
    }

    public int lastIndex() {
        return positions.size() - 1;
    }

    public Position positionAt(int index) {
        return positions.get(index);
    }

    public int indexOf(Position position) {
        int index = positions.indexOf(position);
        if (index < 0) {
            throw new IllegalArgumentException(position + " is not on this route");
        }
        return index;
    }

    /**
     * TEMPORARY: moves along the route and clamps at End (land on or overshoot).
     * This moves to an EndRule Strategy in week3/end-rule.
     */
    public Position advance(Position current, DiceRoll roll) {
        int target = Math.min(indexOf(current) + roll.getValue(), lastIndex());
        return positions.get(target);
    }

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof Route other && positions.equals(other.positions));
    }

    @Override
    public int hashCode() {
        return positions.hashCode();
    }

    @Override
    public String toString() {
        return "Home (Position " + home() + "), "
                + positions.subList(1, lastIndex()).stream()
                .map(Position::toString)
                .collect(Collectors.joining(", "))
                + (lastIndex() > 0 ? ", " : "")
                + "End (Position " + end() + ")";
    }
}