package RenameMe.Player;

import java.util.Objects;

public class TurnCount {
    private final int count;

    public TurnCount() {
        this.count = 0;
    }

    private TurnCount(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Turn count cannot be negative");
        }
        this.count = count;
    }

    public TurnCount increment() {
        return new TurnCount(this.count + 1);
    }

    public int getCount() {
        return count;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TurnCount turnCount = (TurnCount) o;
        return count == turnCount.count;
    }

    @Override
    public int hashCode() {
        return Objects.hash(count);
    }

    @Override
    public String toString() {
        return String.valueOf(count);
    }
}