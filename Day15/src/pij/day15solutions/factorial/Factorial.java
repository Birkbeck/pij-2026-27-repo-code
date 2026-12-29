package pij.day15solutions.factorial;

/** Exercise 1. */
public class Factorial {

    public static int factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n-1);
    }
    /*
    Memoisation is not a good strategy for factorial, at least if we are
    interested in the result of factorial(n) for just a specific value of n.
    The reason is that the above implementation has no duplicate recursive
    calls with the same argument values (in contrast to a straightforward
    implementation of the Fibonacci function).

    However, it /is/ possible to store results for frequent queries with
    the same value of n in a precomputed array and to return the value
    from the array rather computing it explicitly. This is a form of
    "trading space for time" in an algorithm.
    See also: https://en.wikipedia.org/wiki/Lookup_table
     */
}
