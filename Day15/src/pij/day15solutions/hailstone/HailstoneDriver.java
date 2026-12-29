package pij.day15solutions.hailstone;

import java.math.BigInteger;

/**
 * Exercises 4 and 5.
 * Driver class for the Hailstone sequence.
 */
public class HailstoneDriver {
    static void main() {
        int n = 3;
        BigInteger nBig = BigInteger.valueOf(n);
        IO.println(Hailstone.hailstone(n));
        IO.println(Hailstone.hailstoneRedux(nBig));
    }
}
