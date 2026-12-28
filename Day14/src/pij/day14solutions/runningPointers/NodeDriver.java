package pij.day14solutions.runningPointers;

/** Driver for Exercise 9. */
public class NodeDriver {
    static void main() {
        // try different values for the below constants to see whether method
        // endsInNull() works correctly
        final int LENGTH_TO_NULL = 12;
        final int STEM_LENGTH = 15;
        final int CYCLE_LENGTH = 21;

        Node<String> listEndingInNull = Node.makeListEndingInNull(LENGTH_TO_NULL);
        Node<String> lasso = Node.makeListEndingInCycle(STEM_LENGTH, CYCLE_LENGTH);

        IO.println("listEndingInNull.endsInNull(): " + listEndingInNull.endsInNull());
        IO.println("lasso.endsInNull(): " + lasso.endsInNull());
    }
}
