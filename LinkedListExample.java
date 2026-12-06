
import java.util.*;

class LinkedListExample {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        System.out.println("Original List: " + list);

        list.addFirst(5);
        list.addLast(50);

        System.out.println("After Adding: " + list);

        list.removeFirst();
        list.removeLast();

        System.out.println("After Removing: " + list);

        System.out.println("First Element: " + list.getFirst());
        System.out.println("Last Element: " + list.getLast());
    }
}
