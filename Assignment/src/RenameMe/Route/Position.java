package RenameMe.Route;

import RenameMe.Dice.DiceRoll;

import java.util.Objects;

public final class Position {
    private final int value;

    public Position(int value) {
        if (value < 1) {
            throw new IllegalArgumentException("Position cannot be less than 1");
        }
        this.value = value;
    }


    public int getValue() {
        return value;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Position position = (Position) o;
        return value == position.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
