package RenameMe.Player;

import java.util.Objects;
//This adds colour, to do: in arhictecture branch move this out as bad its presentation in domain
public final class Colour {
    public static final Colour RED = new Colour("Red", "\u001B[31m");
    public static final Colour BLUE = new Colour("Blue", "\u001B[34m");
    public static final Colour GREEN = new Colour("Green", "\u001B[32m");
    public static final Colour YELLOW = new Colour("Yellow", "\u001B[33m");

    private final String name;
    private final String escapeSequence;

    private Colour(String name, String escapeSequence) {
        this.name = Objects.requireNonNull(name, "name");
        this.escapeSequence = Objects.requireNonNull(escapeSequence, "escapeSequence");
    }

    public String getName() {
        return name;
    }

    public String getEscapeSequence() {
        return escapeSequence;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        return o instanceof Colour other && name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return name;
    }

}
