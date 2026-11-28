package pij.day17.mystery;

/** Exercise 1. */
public class WarmUpMystery {

    private static void helper(boolean aFlag) {
        final int MAX = 20;
        for (int i = 0; i < MAX; i++) {
            IO.print(aFlag ? "A" : "B");
        }
    }

    static void main() {
        Runnable rA = () -> helper(true);
        Runnable rB = () -> helper(false);
        new Thread(rA).start();
        new Thread(rB).start();
    }
}
