package RenameMe.Dice;

import java.util.Objects;

public final class DiceRoll implements Comparable<DiceRoll>{
    private final int value;

    public DiceRoll(int value) {
        if (value < 1) {
            throw new IllegalArgumentException("Dice roll must be at least 1"); //TO DO: add more validation?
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
        DiceRoll diceRoll = (DiceRoll) o;
        return value == diceRoll.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }

    @Override
    public int compareTo(DiceRoll other) {
        Objects.requireNonNull(other, "other");
        return Integer.compare(value, other.value);
    }
}