import java.util.*;

public class StackExample {
    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        System.out.println("Stack: " + stack);

        System.out.println("Top element: " + stack.peek());

        stack.pop();
        System.out.println("After pop: " + stack);

        System.out.println("Search 20: " + stack.search(20));

        System.out.println("Is empty: " + stack.empty());
    }
}