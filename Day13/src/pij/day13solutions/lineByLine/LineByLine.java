package pij.day13solutions.lineByLine;

public class LineByLine {
    public static void printNumbers(int n) {
        if (n <= 0) {
            return;
        }
        IO.println(n);
        printNumbers(n-2);
        printNumbers(n-3);
        IO.println(n);
    }
/*
We can approach this exercise by running the method "in our head", keeping
notes as follows:
- write down whenever a new method call to printNumbers is made, e.g., as p(6)
  for a call printNumbers(n) where n == 6
- indent the method calls to show how deep on the call stack we are, so we
  see which method call led to which other method call
- remove the indentation for a method call after you return from it
- whenever IO.println(n) is called, write down its output

Workings:

p(6)
6
  p(4)
  4
    p(2)
    2
      p(0)
      p(-1)
    2
    p(1)
    1
      p(-1)
      p(-2)
    1
  4
  p(3)
  3
    p(1)
    1
      p(-1)
      p(-2)
    1
    p(0)
  3
6

Output:

6
4
2
2
1
1
4
3
1
1
3
6

*/

}
