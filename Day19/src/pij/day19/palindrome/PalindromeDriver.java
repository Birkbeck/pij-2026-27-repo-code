package pij.day19.palindrome;

public class PalindromeDriver {
    public static void main(String[] args) {
        String input = "abcba";
        boolean expected = true;
        boolean actualRec = Palindrome.isPalindromeRec(input);
        boolean actualLoop = Palindrome.isPalindromeLoop(input);
        IO.println("Input:            " + input);
        IO.println("Expected:         " + expected);
        IO.println("Actual recursive: " + actualRec);
        IO.println("Actual with loop: " + actualLoop);
    }
}
