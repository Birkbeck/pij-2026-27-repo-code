package pij.day13solutions.fibonacciLoop;

public class FibLoopDriver {
    static void main() {
        int input = 6;
        long result = FibLoop.fibIterative(input);
        IO.println("fib(" + input + ") = " + result);
    }
}
