package pij.day13solutions.mergesortRedux;

import java.util.List;

// Exercise 11.
public class GenericMergeSorterDriver {
    static void main() {
        List<String> words = List.of("c", "a", "e", "b", "d");
        List<String> mergeSorted = GenericMergeSorter.mergesort(words);
        IO.println(mergeSorted);
    }
}
