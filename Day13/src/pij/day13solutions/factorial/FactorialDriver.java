package pij.day13solutions.factorial;

public class FactorialDriver {
    static void main() {
        int n = 5;
        IO.println("factorial(" + n + ") = "
                + Factorial.factorialRecursive(n) + " (by recursion)");
        IO.println("factorial(" + n + ") = "
                + Factorial.factorialIterative(n) + " (by iteration)");
    }
}
