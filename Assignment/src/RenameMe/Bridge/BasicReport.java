package RenameMe.Bridge;

import java.util.Objects;

//reports winner and total turns
public class BasicReport implements GameReport {
    private final ReportPrinter printer;

    public BasicReport(ReportPrinter printer) {
        this.printer = Objects.requireNonNull(printer, "printer");
    }

    @Override
    public void print(GameSummary summary) {
        printer.heading("Game over");
        printer.line("Winning player: " + summary.winner());
        printer.line("Total turns: " + summary.totalTurns());
    }
}