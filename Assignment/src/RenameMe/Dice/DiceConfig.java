package RenameMe.Dice;

public enum DiceConfig {
    ONE(new SingleDiceShakerFactory()),
    TWO(new DoubleDiceShakerFactory());

    private final DiceShakerFactory factory;

    DiceConfig(DiceShakerFactory factory) {
        this.factory = factory;
    }

    public DiceShakerFactory factory() {
        return factory;
    }
}