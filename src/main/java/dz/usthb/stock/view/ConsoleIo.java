package dz.usthb.stock.view;

import java.util.Scanner;

/** Singleton: System.in is one shared resource, so there is one reader for it. */
public final class ConsoleIo implements Io {
    private static ConsoleIo instance;
    private final Scanner scanner = new Scanner(System.in);

    private ConsoleIo() { }

    public static synchronized ConsoleIo getInstance() {
        if (instance == null) instance = new ConsoleIo();
        return instance;
    }

    @Override public String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    @Override public void print(String text) { System.out.println(text); }
}
