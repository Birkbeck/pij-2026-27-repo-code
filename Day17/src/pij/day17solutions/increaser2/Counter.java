package pij.day17solutions.increaser2;

/** Exercise 4, with /external/ synchronisation. */
public class Counter {
    // Class Counter is /not/ changed!
    private int n;

    public void increase() {
        this.n++;
    }

    public int getCount() {
        return this.n;
    }
}
