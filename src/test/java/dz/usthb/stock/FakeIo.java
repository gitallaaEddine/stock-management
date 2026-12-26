package dz.usthb.stock;

import dz.usthb.stock.view.Io;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/** Scripted terminal for tests. */
public class FakeIo implements Io {
    private final Deque<String> inputs;
    public final StringBuilder output = new StringBuilder();

    public FakeIo(String... inputs) { this.inputs = new ArrayDeque<>(Arrays.asList(inputs)); }

    @Override public String readLine(String prompt) { return inputs.remove(); }
    @Override public void print(String text) { output.append(text).append('\n'); }
}
