package pij.day20.webCounter;

import java.util.concurrent.atomic.AtomicInteger;

public class WebCounter {
    private final AtomicInteger counter = new AtomicInteger();

    public int incrementViews() {
        return counter.incrementAndGet();
    }

    public int getViews() {
        return counter.get();
    }
}
