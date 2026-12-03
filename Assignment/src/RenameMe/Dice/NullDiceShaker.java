package RenameMe.Dice;

import RenameMe.DiceShaker;

import java.util.Collections;
import java.util.Iterator;

public class NullDiceShaker implements DiceShaker {
    @Override
    public Iterator<DiceRoll> iterator() {
        return Collections.emptyIterator();
    }
}

