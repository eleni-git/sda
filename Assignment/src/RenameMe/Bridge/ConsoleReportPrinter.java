package RenameMe.Bridge;

import java.io.PrintStream;
import java.util.Objects;

//console
public class ConsoleReportPrinter implements ReportPrinter {
    private final PrintStream out;

    public ConsoleReportPrinter(PrintStream out) {
        this.out = Objects.requireNonNull(out, "out");
    }

    @Override
    public void heading(String text) {
        out.println("########################################");
        out.println("# " + text);
        out.println("########################################");
    }

    @Override
    public void line(String text) {
        out.println(text);
    }
}