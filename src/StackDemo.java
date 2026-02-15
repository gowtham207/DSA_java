import java.util.Stack;

public class StackDemo {

    /*
     * Stack is a linear data structure that follows the Last In First Out (LIFO)
     * principle.
     * 
     * 
     * operations:
     * 1. push: adds an element to the top of the stack.
     * 2. pop: removes and returns the top element of the stack.
     * 3. peek: returns the top element of the stack without removing it.
     * 4. isEmpty: checks if the stack is empty.
     * 
     */

    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<Integer>();

        // add the values in the stack
        stack.push(1);
        stack.push(2);

        // printing the stack
        System.out.println("Printing the Stack" + stack);

        // get the peek value of the stack
        System.out.println(stack.peek());
        System.out.println(stack.pop());
        System.out.println(stack.pop());

        System.out.println(stack.isEmpty()); // Output: false

    }
}
