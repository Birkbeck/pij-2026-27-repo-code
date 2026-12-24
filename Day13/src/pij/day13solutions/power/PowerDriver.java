package pij.day13solutions.power;

public class PowerDriver {
    static void main() {
        int base = 2;
        int exponent = 3;
        IO.println(base + "^" + exponent + " = "
                + Power.powRecursive(base, exponent) + " (by recursion)");
        IO.println(base + "^" + exponent + " = "
                + Power.powIterative(base, exponent) + " (by iteration)");
    }
}
