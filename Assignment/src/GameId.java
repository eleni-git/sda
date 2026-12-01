import java.util.Objects;

public class GameId {
    private final String id;

    public GameId(String id) {
        Objects.requireNonNull(id, "Game ID cannot be null");
        if (id.isBlank()) {
            throw new IllegalArgumentException("Game ID cannot be blank");
        }
        this.id = id;
    }

    public String getId() {
        return id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GameId gameId = (GameId) o;
        return id.equals(gameId.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "GameId{id='" + id + "'}";
    }
}