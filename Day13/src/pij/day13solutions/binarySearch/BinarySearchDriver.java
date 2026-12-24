package pij.day13solutions.binarySearch;

import java.util.List;

public class BinarySearchDriver {
    static void main() {
        List<Integer> list = List.of(2, 3, 5, 7, 9, 14, 16, 18, 20);
        int valueIn = 17;
        IO.println(BinarySearch.find(list, valueIn));

        int valueNotIn = 7;
        IO.println(BinarySearch.find(list, valueNotIn));

    }
}
