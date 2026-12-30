package pij.day17solutions.increaser1;

/** Exercise 4, with /internal/ synchronisation. */
public class Increaser implements Runnable {
    // Class Increaser is /not/ changed!
    private Counter c;

    public Increaser(Counter counter) {
        this.c = counter;
    }

    @Override
    public void run() {
        final int NUMBER_OF_INCREASES = 1000;
        IO.println("Starting at " + c.getCount());
        for (int i = 0; i < NUMBER_OF_INCREASES; i++) {
            this.c.increase();
        }
        IO.println("Stopping at " + c.getCount());
    }
    static void main() {
        final int NUMBER_OF_THREADS = 100;
        Counter counter = new Counter();
        for (int i = 0; i < NUMBER_OF_THREADS; i++) {
            Increaser increaserTask = new Increaser(counter);
            Thread t = new Thread(increaserTask);
            t.start();
        }
    }
}
