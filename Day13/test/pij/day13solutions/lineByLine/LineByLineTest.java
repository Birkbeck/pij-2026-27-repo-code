package pij.day13solutions.lineByLine;

import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Exercise 2. Validates the manually found answer by running the code.
 */
class LineByLineTest {

    @Test
    void testPrintNumbers() {
        assertTimeout(Duration.ofSeconds(1),
                () -> {
                    LineByLine.printNumbers(6);
                });
    }
}