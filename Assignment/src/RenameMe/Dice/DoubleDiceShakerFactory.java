package RenameMe.Dice;

public class DoubleDiceShakerFactory implements DiceShakerFactory {
    private final DiceShakerFactory single = new SingleDiceShakerFactory();

    @Override
    public DiceShaker create() {
        return new AddedDiceDecorator(single.create());
    }
}