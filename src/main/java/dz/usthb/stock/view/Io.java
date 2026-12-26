package dz.usthb.stock.view;

/** The only door to the terminal; tests replace it with a fake. */
public interface Io {
    String readLine(String prompt);
    void print(String text);
}
