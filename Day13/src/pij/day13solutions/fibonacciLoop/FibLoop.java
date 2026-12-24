package pij.day13solutions.fibonacciLoop;

// Exercise 10, 11, and 14.
// For the recursive version, please see pij.day13.fibonacci.Fibonacci.
public class FibLoop {
    public static long fibIterative(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Illegal negative value " + n);
        }
        if (n == 0 || n == 1) {
            return n;
        }
        // n > 1: fib(n) = fib(n-2) + fib(n-1)
        long secondToLast = 0;
        long last = 1;
        long result = -1; // dummy initalisation
        for (int i = 2; i <= n; i++) {
            result = secondToLast + last; // now contains fib(i)
            secondToLast = last;
            last = result;
        }
        return result;
    }

    // Exercise 11:
    // The recursive method is not tail recursive as the recursive call is not
    // the last computation: in
    //    fib(n-1) + fib(n-2)
    // the results of the recursive calls still need to be added up.

    // Exercise 14:
    // The highest number of stack frames needed at the same time (!) for a
    // computation of fibonacci(n) is n - 1.
    // - If n is at most 1, we need only 1 stack frame.
    // - If n is 2 or greater, we have the stack frame for n itself.
    //   Additionally, we use first all the n - 2 stack frames for the call
    //   fibonacci(n-1); when the method call finishes, these stack frames have
    //   all been released (!); and only then do we use the n - 3 stack frames
    //   for the call to fibonacci(n-2).
}
