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
//TOdO: formative feedback given here
    @Override
    public void line(String text) {
        out.println(text);
    } //game code has produced the text
    //game code should create a payload/structured object to create the string
}