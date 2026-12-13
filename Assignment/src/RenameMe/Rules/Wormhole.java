package RenameMe.Rules;

import RenameMe.Route.Position;
import java.util.Objects;

public final class Wormhole {
    private final Position first;
    private final Position second;

    public Wormhole(Position first, Position second) {
        this.first = Objects.requireNonNull(first, "first");
        this.second = Objects.requireNonNull(second, "second");
        if (first.equals(second)) {
            throw new IllegalArgumentException("A wormhole needs two distinct positions, got " + first);
        }
    }

    public Position getFirst() {
        return first;
    }

    public Position getSecond() {
        return second;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Wormhole other)) {
            return false;
        }
        return (first.equals(other.first) && second.equals(other.second))
                || (first.equals(other.second) && second.equals(other.first));
    }

    @Override
    public int hashCode() {
        return first.hashCode() + second.hashCode();
    }

    @Override
    public String toString() {
        return first + " <-> " + second;
    }
}