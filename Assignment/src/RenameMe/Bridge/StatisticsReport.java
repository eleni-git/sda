package RenameMe.Bridge;

import RenameMe.Dice.DiceRoll;
import java.util.Collections;
import java.util.Objects;

// The basic report plus play statistics -reuses BasicReport by composition
public class StatisticsReport implements GameReport {
    private final ReportPrinter printer;
    private final GameReport basic;

    public StatisticsReport(ReportPrinter printer) {
        this.printer = Objects.requireNonNull(printer, "printer");
        this.basic = new BasicReport(printer);
    }

    @Override
    public void print(GameSummary summary) {
        basic.print(summary);
        summary.turnsPerPlayer().forEach((colour, turns) ->
                printer.line(colour + " took " + turns + " turns"));
        DiceRoll highest = Collections.max(summary.rolls());   // uses DiceRoll's Comparable
        double average = summary.rolls().stream()
                .mapToInt(DiceRoll::getValue)
                .average()
                .orElse(0);
        printer.line("Highest roll: " + highest);
        printer.line(String.format("Average roll: %.2f", average));
    }
}