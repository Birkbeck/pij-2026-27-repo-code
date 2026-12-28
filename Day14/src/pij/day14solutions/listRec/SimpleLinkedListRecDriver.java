package pij.day14solutions.listRec;

import pij.day14.list.SimpleList;
import pij.day14solutions.list.SimpleListDriver;

/**
 * Exercise 7.
 * Driver class for interface SimpleList and class SimpleLinkedListRec.
 */
public class SimpleLinkedListRecDriver {


    private static SimpleLinkedListRec<Integer> makeTestData() {
        SimpleLinkedListRec<Integer> result = new SimpleLinkedListRec<>();
        result.add(0, 100);
        result.add(1, 101);
        result.add(2, 102);
        result.add(3, 103);
        return result;
    }

    static void main() {
        SimpleList<Integer> simpleList = new SimpleLinkedListRec<>();

        // method driveInteger in class SimpleListDriver can work with
        // *arbitrary* implementations of interface SimpleList<Integer>,
        // including SimpleLinkedListRec<Integer>!
        SimpleListDriver.driveInteger(simpleList);

        SimpleLinkedListRec<Integer> myList = makeTestData();
        SimpleLinkedListRec<Integer> copy = new SimpleLinkedListRec<>(myList);
        IO.println(myList);
        IO.println(copy);
    }
}
