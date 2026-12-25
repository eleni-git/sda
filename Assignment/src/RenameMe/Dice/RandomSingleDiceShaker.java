package RenameMe.Dice;

import java.util.Iterator;
import java.util.Random;

public class RandomSingleDiceShaker implements DiceShaker {


    private final Random random = new Random();

    @Override
    public Iterator<DiceRoll> iterator() {
        return new Iterator<>() {
            @Override
            public boolean hasNext() {
                return true;
            }

            @Override
            public DiceRoll next() {
                return new DiceRoll(random.nextInt(6) + 1);
            }
        };
    }
}