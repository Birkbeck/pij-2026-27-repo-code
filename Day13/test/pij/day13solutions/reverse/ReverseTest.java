package pij.day13solutions.reverse;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Exercise 3. The test cases were not required, but can be helpful for TDD
 * and for validating that the method has the expected results.
 */
class ReverseTest {

    @Test
    void testReverse_Empty() {
        String input = "";
        String expected = "";
        String actual = Reverse.reverse(input);
        assertEquals(expected, actual);
    }

    @Test
    void testReverse_Length1() {
        String input = "a";
        String expected = "a";
        String actual = Reverse.reverse(input);
        assertEquals(expected, actual);
    }

    @Test
    void testReverse_Length2CharsSame() {
        String input = "aa";
        String expected = "aa";
        String actual = Reverse.reverse(input);
        assertEquals(expected, actual);
    }

    @Test
    void testReverse_Length2CharsDifferent() {
        String input = "ab";
        String expected = "ba";
        String actual = Reverse.reverse(input);
        assertEquals(expected, actual);
    }

    @Test
    void testReverse_Length5AllCharsDifferent() {
        String input = "abcde";
        String expected = "edcba";
        String actual = Reverse.reverse(input);
        assertEquals(expected, actual);
    }

    // testing on null as input would normally be good as well,
    // but the exercise does not specify what is supposed to happen
    // in this case
}