package pij.day15solutions.graph;

import java.util.Set;

public class GraphDriver {

    private static void driveInteger() {
        Graph<Integer> g = new Graph<>();
        final int FIRST_VALUE = 20;
        final int NUMBER_OF_NODES = 5;
        for (int i = FIRST_VALUE; i < FIRST_VALUE+NUMBER_OF_NODES; i++) {
            g.addNode(i); // node at index has data index+FIRST_VALUE
        }
        g.addEdge(0, 1);
        g.addEdge(1, 0);
        g.addEdge(4, 1);
        g.addEdge(1, 2);
        g.addEdge(2, 2);
        for (int i = 0; i < NUMBER_OF_NODES; i++) {
            int size = g.sizeFrom(i);
            IO.println("Nodes reachable from node " + i + ": " + size);
        }
        for (int i = 0; i < NUMBER_OF_NODES; i++) {
            Set<Integer> values = g.getDataFrom(i);
            IO.println("Data reachable from node " + i + ": " + values);
        }
    }
    static void main() {
        driveInteger();
    }
}
