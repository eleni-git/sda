package RenameMe.Dice;

public class SingleDiceShakerFactory implements DiceShakerFactory {
    @Override
    public DiceShaker create() {
        return new RandomSingleDiceShaker();
    }
}