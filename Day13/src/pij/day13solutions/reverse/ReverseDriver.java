package pij.day13solutions.reverse;

/**
 * Driver class for Reverse.
 */
public class ReverseDriver {
    static void main() {
        String input = "abcde";
        String actual = Reverse.reverse(input);
        IO.println("Input:   " + input);
        IO.println("Reverse: " + actual);
    }
}
