package RenameMe.Bridge;

import java.io.PrintStream;
import java.util.Objects;

//prints in markdown
public class MarkdownReportPrinter implements ReportPrinter {
    private final PrintStream out;

    public MarkdownReportPrinter(PrintStream out) {
        this.out = Objects.requireNonNull(out, "out");
    }

    @Override
    public void heading(String text) {
        out.println("## " + text);
        out.println();
    }

    @Override
    public void line(String text) {
        out.println("- " + text);
    }
}