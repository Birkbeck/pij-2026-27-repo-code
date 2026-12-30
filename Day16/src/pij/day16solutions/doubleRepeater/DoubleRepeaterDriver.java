package pij.day16solutions.doubleRepeater;

import pij.day16.doubleRepeater.DoubleRepeater;

/**
 * Exercise 1.
 * Driver class for DoubleRepeater.
 */
public class DoubleRepeaterDriver {
    static void main() {
        final double INPUT = 256;
        final int TIMES = 3;

        // lambda expression for two times the number
        IO.println(DoubleRepeater.repeat(x -> 2*x, INPUT, TIMES));

        // Math.sqrt via lambda
        IO.println(DoubleRepeater.repeat(x -> Math.sqrt(x), INPUT, TIMES));

        // Math.sqrt via method reference (no ->)
        IO.println(DoubleRepeater.repeat(Math::sqrt, INPUT, TIMES));
    }
}
