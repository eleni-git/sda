package RenameMe.Dice;

import RenameMe.DiceShaker;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class FixedDiceShaker  implements DiceShaker {
        private final int[] shakes;

    public FixedDiceShaker(int... shakes) {
        this.shakes = Arrays.copyOf(shakes, shakes.length);
    }

        @Override
        public Iterator<DiceRoll> iterator() {
            return new FixedDiceIterator();
        }

        private class FixedDiceIterator implements Iterator<DiceRoll> {
            private int index = 0;

            @Override
            public boolean hasNext() {
                return index < shakes.length;
            }

            @Override
            public DiceRoll next() {
                if (!hasNext()) {
                    throw new NoSuchElementException("No more dice shakes left in the fixed sequence.");
                }
                return new DiceRoll(shakes[index++]);
            }
        }
}
