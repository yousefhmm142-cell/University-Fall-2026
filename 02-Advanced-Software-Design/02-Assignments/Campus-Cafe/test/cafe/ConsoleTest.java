package cafe;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.Test;

/** Runs the real Main with typed input, so all patterns are tested together. */
class ConsoleTest {
    private static String run(String... keys) {
        InputStream oldIn = System.in;
        PrintStream oldOut = System.out;
        ByteArrayOutputStream screen = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream((String.join("\n", keys) + "\n").getBytes()));
            System.setOut(new PrintStream(screen, true));
            Main.main(new String[0]);
        } finally {
            System.setIn(oldIn);
            System.setOut(oldOut);
        }
        return screen.toString();
    }

    @Test void customerOrdersPaysAndCollects() {
        String screen = run("1", "Yousef", "1", "1", "1", "2", "3", "0", "3", "2",   // espresso + 3 extras, student
                "4", "2", "4111111111111111",                                       // card
                "3", "1", "1", "3", "1", "1", "3", "1", "1",                         // three steps
                "2", "Yousef", "0", "4", "0");
        assertTrue(screen.contains("Espresso, Extra Shot, Milk, Syrup"));
        assertTrue(screen.contains("takings: 8.07 ILS"));
        assertTrue(screen.contains("collected, enjoy!"));
    }

    @Test void customersDoNotSeeEachOthersMessages() {
        String screen = run("1", "Ali", "1", "3", "0", "4", "1", "5", "2", "Sara", "0");
        assertTrue(screen.contains("No orders for Sara yet."));
    }

    @Test void stoppedMessagesStayStopped() {
        String screen = run("1", "Ali", "1", "3", "0", "4", "1", "5", "2", "Ali", "1",
                "3", "1", "1", "2", "Ali", "0", "0");
        assertFalse(screen.contains("we are preparing it now"));
    }

    @Test void wrongInputIsAskedAgainAndEndOfInputIsSafe() {
        String screen = run("abc", "9", "1", "Ali");
        assertTrue(screen.contains("Please type a number from 0 to 4."));
        assertTrue(screen.contains("Goodbye!"));
    }
}
