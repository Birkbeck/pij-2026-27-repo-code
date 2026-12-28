package pij.day14solutions.tree;

/** Driver class for Exercise 2. */
public class TreeRunnerExercise2 {
    static void main() {
        TreeNode<Integer> leaf = new TreeNode<>(3);
        TreeNode<Integer> middle = new TreeNode<>(2, leaf);
        TreeNode<Integer> root = new TreeNode<>(1, middle);
        root.printTreePreOrder();
        /* Printout:
1
2
3
3
2
3
3
         We observe that 1 is printed once, 2 is printed twice, and 3 is
         printed four times.
         The reason is that the node with value 2 is reached in two different
         ways from the node with value 1, once as its left child and once as
         its right child. Similarly, the node with value 3 is both the left
         child and the right child of the node with value 2.
         */
    }
}
