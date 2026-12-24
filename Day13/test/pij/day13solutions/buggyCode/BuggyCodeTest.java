package pij.day13solutions.buggyCode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

// comment out the next line to test the repaired code instead
import pij.day13.buggyCode.BuggyCode;

/**
 * Exercise 1. Test cases for different kinds of input on which buggyMethod
 * has a stack overflow in the spirit of "find bugs once".
 */
class BuggyCodeTest {
    @Test
    void testBuggyMethod_OddPositive() {
        String actual = BuggyCode.buggyMethod(3);
        assertNotNull(actual);
    }
    @Test
    void testBuggyMethod_OddNegative() {
        String actual = BuggyCode.buggyMethod(-9);
        assertNotNull(actual);
    }
    @Test
    void testBuggyMethod_EvenNegative() {
        String actual = BuggyCode.buggyMethod(-8);
        assertNotNull(actual);
    }
}