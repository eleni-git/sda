package RenameMe.Game;

public enum BoardSize {
    SMALL(new SmallGameFactory()),
    LARGE(new LargeGameFactory());

    private final GameFactory factory;

    BoardSize(GameFactory factory) {
        this.factory = factory;
    }

    public GameFactory factory() {
        return factory;
    }
}