import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatorTest {
    @Test
    void chainsAllFourOperations() {
        List<String> feedback = run("10 + 5 - 3 * 2 / 4 s");

        assertEquals(List.of("Result: 15.0", "Result: 12.0", "Result: 24.0", "Result: 6.0"), feedback);
    }

    @Test
    void clearsThePreviousResultAndStopsAtTheExitCommand() {
        List<String> feedback = run("8 * 2 C 3 + 2 S 1 + 1");

        assertEquals(List.of("Result: 16.0", "Result: 0.0", "Result: 5.0"), feedback);
    }

    @Test
    void retriesAnInvalidNumberOrOperator() {
        List<String> feedback = run("word 3 ? + nope 4 S");

        assertEquals(List.of(
                "Error: enter a valid number.",
                "Error: unsupported operator.",
                "Error: enter a valid number.",
                "Result: 7.0"
        ), feedback);
    }

    @Test
    void rejectsDivisionByZeroWithoutLosingTheCurrentResult() {
        List<String> feedback = run("9 / 0 + 1 S");

        assertEquals(List.of("Error: division by zero.", "Result: 10.0"), feedback);
    }

    private static List<String> run(String input) {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try (PrintStream capturedOut = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(capturedOut);
            Calculator.main(new String[0]);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
        return output.toString(StandardCharsets.UTF_8)
                .lines()
                .filter(line -> line.startsWith("Result: ") || line.startsWith("Error: "))
                .toList();
    }
}
