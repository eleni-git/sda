package RenameMe.Bridge;

// Implementor side of the bridge: how report text is written.
public interface ReportPrinter {
    void heading(String text);

    void line(String text);
}