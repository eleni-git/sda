package RenameMe.Dice;

import java.util.Iterator;
import java.util.Objects;

// Decorator: adds one more die to every roll of the wrapped shaker
public final class AddedDiceDecorator implements DiceShaker {
    private final DiceShaker component;
    private final DiceShaker extraDie;

    public AddedDiceDecorator(DiceShaker component) {
        this(component, new RandomSingleDiceShaker());
    }

    AddedDiceDecorator(DiceShaker component, DiceShaker extraDie) {
        this.component = Objects.requireNonNull(component, "component");
        this.extraDie = Objects.requireNonNull(extraDie, "extraDie");
    }

    @Override
    public Iterator<DiceRoll> iterator() {
        Iterator<DiceRoll> base = component.iterator();
        Iterator<DiceRoll> extra = extraDie.iterator();
        return new Iterator<>() {
            @Override
            public boolean hasNext() {
                return base.hasNext() && extra.hasNext();
            }

            @Override
            public DiceRoll next() {
                return new DiceRoll(base.next().getValue() + extra.next().getValue());
            }
        };
    }
}