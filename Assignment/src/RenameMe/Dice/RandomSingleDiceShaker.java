package RenameMe.Dice;

import java.util.Iterator;

public class RandomSingleDiceShaker extends AbstractRandomDiceShaker {

    @Override
    public Iterator<DiceRoll> iterator() {
        return new RandomSingleDiceIterator();
    }

    private class RandomSingleDiceIterator implements Iterator<DiceRoll> {
        @Override
        public boolean hasNext() {
            return true;
        }

        @Override
        public DiceRoll next() {
            return new DiceRoll(shakeSingleDie());
        }
    }
}