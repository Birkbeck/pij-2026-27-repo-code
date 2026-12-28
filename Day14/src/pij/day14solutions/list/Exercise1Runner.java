package pij.day14solutions.list;

/** Runner class for Exercise 1. */
public class Exercise1Runner {
    static void main() {
        Node<String> myNode = Node.createSelfLoop();

        // The call to myNode.size() does not terminate: the path from myNode
        // does not end (the path is infinite). Note that the loop-based
        // implementation of method size() uses constant memory on the call
        // stack and does _not_ throw a StackOverflowError! A recursive
        // implementation of method size() in Java would quickly run out of
        // stack memory.
        int size = myNode.size();

        // The following instruction is never reached, so nothing is printed:
        IO.println(size);
    }
}
