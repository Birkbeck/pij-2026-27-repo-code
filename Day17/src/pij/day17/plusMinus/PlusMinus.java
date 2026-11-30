package pij.day17.plusMinus;

/** Compact example for a non-determinstic program with several threads. */
public class PlusMinus {
    public static final int MAX = 100_000;
    public static void runThreads() {
        int[] array = { 0 };
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < MAX; i++) {
                array[0]++;
            }
            IO.println(array[0]);
        } );
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < MAX; i++) {
                array[0]--;
            }
            IO.println(array[0]);
        } );
        t1.start();
        t2.start();
    }

    static void main() {
        runThreads();
    }
}
