package dz.usthb.stock.view;

/** Input and display for this module only. Add methods here; no business rules. */
public class PurchaseView {
    private final Io io;
    private final InputReader input;

    public PurchaseView(Io io, InputReader input) {
        this.io = io;
        this.input = input;
    }

    public Io io() { return io; }
}
