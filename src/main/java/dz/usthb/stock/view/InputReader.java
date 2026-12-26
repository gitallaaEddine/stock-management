package dz.usthb.stock.view;

import java.math.BigDecimal;

/** Asks again until the input is valid. */
public class InputReader {
    private final Io io;

    public InputReader(Io io) { this.io = io; }

    public String text(String label) {
        while (true) {
            String value = io.readLine(label + ": ");
            if (!value.isBlank()) return value;
            io.print(label + " must not be empty.");
        }
    }

    public String optionalText(String label) { return io.readLine(label + " (optional): "); }

    public int integer(String label, int minimum) {
        while (true) {
            try {
                int value = Integer.parseInt(io.readLine(label + ": "));
                if (value >= minimum) return value;
            } catch (NumberFormatException ignored) {
                // falls through to the message below
            }
            io.print("Enter a whole number, at least " + minimum + ".");
        }
    }

    public BigDecimal money(String label) {
        while (true) {
            try {
                BigDecimal value = new BigDecimal(io.readLine(label + ": "));
                if (value.signum() >= 0 && value.scale() >= 0 && value.scale() <= 2) return value;
            } catch (NumberFormatException ignored) {
                // falls through to the message below
            }
            io.print("Enter a positive amount with at most 2 decimals, for example 150.50.");
        }
    }

    public boolean confirm(String question) {
        return io.readLine(question + " (y/n): ").equalsIgnoreCase("y");
    }
}
