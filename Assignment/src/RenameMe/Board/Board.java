package RenameMe.Board;

import RenameMe.Route.Position;
import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;

/**
 * Immutable square board. Numbering snakes from the bottom-left.
 *
 * Considered small/large inheriting like in the lab, but chose composition over inheritance
 */
//check in lab if above comment with justification suitable for it or if that needs to stay elsewhere
public final class Board {

    public static final Board SMALL = new Board("Small", 5);
    public static final Board LARGE = new Board("Large", 6);

    private final String name;
    private final int side;
    private final List<Position> positions;

    private Board(String name, int side) {
        if (side < 2) {
            throw new IllegalArgumentException("Board side must be at least 2");
        }
        this.name = Objects.requireNonNull(name, "name");
        this.side = side;
        this.positions = IntStream.rangeClosed(1, side * side)
                .mapToObj(Position::new)
                .toList();
    }

    public String getName() {
        return name;
    }

    public int getRows() {
        return side;
    }

    public int getColumns() {
        return side;
    }

    public int getSize() {
        return side * side;
    }

    public List<Position> getPositions() {
        return positions;
    }

    public Position positionAt(int row, int column) {
        if (row < 0 || row >= side || column < 0 || column >= side) {
            throw new IndexOutOfBoundsException("No cell at row " + row + ", column " + column);
        }
        int offset = (row % 2 == 0) ? column + 1 : side - column;
        return positions.get(row * side + offset - 1);
    }

    public int rowOf(Position position) {
        return (checked(position) - 1) / side;
    }

    public int columnOf(Position position) {
        int zeroBased = (checked(position) - 1) % side;
        return (rowOf(position) % 2 == 0) ? zeroBased : side - 1 - zeroBased;
    }

    private int checked(Position position) {
        if (position.getValue() > getSize()) {
            throw new IllegalArgumentException(position + " is not on the " + name + " board");
        }
        return position.getValue();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        return o instanceof Board other && name.equals(other.name) && side == other.side;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, side);
    }

    @Override
    public String toString() {
        return String.format("%s: rows=%d columns=%d", name, side, side);
    }
}

