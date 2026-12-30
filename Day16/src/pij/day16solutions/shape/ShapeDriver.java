package pij.day16solutions.shape;

import pij.day16.shape.OneDimensionalShape;
import pij.day16.shape.TwoDimensionalShape;

/**
 * Exercise 2.
 * Driver class for OneDimensionalShape and TwoDimensionalShape object
 * creation by lambda expressions where possible and by anonymous classes.
 */
public class ShapeDriver {
    static void main() {
        // Can we implement the interfaces by lambda expressions?

        // yes (it's a functional interface), although it is not too exciting
        OneDimensionalShape s1 = () -> 1.5;

        // no, it is not a functional interface (2 abstract methods)
        TwoDimensionalShape s2 = null;

        IO.println(s1.getHeight()); // works without problems
        //IO.println(s2.getHeight()); // throws a NullPointerException

        // Implementing the interfaces using abstract classes:
        OneDimensionalShape s1a = new OneDimensionalShape() {
            // rather verbose; a lambda expression would be more convenient
            @Override
            public double getHeight() {
                return 2.5;
            }
        };
        TwoDimensionalShape s2a = new TwoDimensionalShape() {
            // rather verbose; alas, a lambda expression is not an option
            @Override
            public double getHeight() {
                return 3.5;
            }

            @Override
            public double getWidth() {
                return 4.5;
            }
        };

        IO.println(s1a.getHeight()); // works without problems
        IO.println(s2a.getHeight()); // works without problems
    }
}
