package RenameMe.Dice;

import java.util.Iterator;

public class RandomDoubleDiceShaker extends AbstractRandomDiceShaker {

    @Override
    public Iterator<DiceRoll> iterator() {
        return new RandomDoubleDiceIterator();
    }

    private class RandomDoubleDiceIterator implements Iterator<DiceRoll> {
        @Override
        public boolean hasNext() {
            return true;
        }

        @Override
        public DiceRoll next() {
            return new DiceRoll(shakeSingleDie() + shakeSingleDie());
        }
    }
}
