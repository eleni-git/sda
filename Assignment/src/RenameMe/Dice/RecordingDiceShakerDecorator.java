package RenameMe.Dice;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

// Decorator records rolls for save + replayu
public final class RecordingDiceShakerDecorator implements DiceShaker {
    private final DiceShaker component;
    private final List<DiceRoll> recorded = new ArrayList<>();

    public RecordingDiceShakerDecorator(DiceShaker component) {
        this.component = Objects.requireNonNull(component, "component");
    }

    @Override
    public Iterator<DiceRoll> iterator() {
        Iterator<DiceRoll> inner = component.iterator();
        return new Iterator<>() {
            @Override
            public boolean hasNext() {
                return inner.hasNext();
            }

            @Override
            public DiceRoll next() {
                DiceRoll roll = inner.next();
                recorded.add(roll);
                return roll;
            }
        };
    }

    //one recorder per game.
    public List<DiceRoll> rolls() {
        return List.copyOf(recorded);
    }
}