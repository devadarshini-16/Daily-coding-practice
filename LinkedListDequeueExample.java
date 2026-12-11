import java.util.*;

public class LinkedListDequeExample {
    public static void main(String[] args) {

        Deque<Integer> deque = new LinkedList<>();

        deque.offerFirst(10);
        deque.offerLast(20);
        deque.offerFirst(5);
        deque.offerLast(30);

        System.out.println("Deque: " + deque);

        System.out.println("First: " + deque.getFirst());
        System.out.println("Last: " + deque.getLast());

        deque.pollFirst();
        System.out.println("After pollFirst: " + deque);

        deque.pollLast();
        System.out.println("After pollLast: " + deque);
    }
}