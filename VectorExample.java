import java.util.*;

public class VectorExample {
    public static void main(String[] args) {

        Vector<Integer> vector = new Vector<>();

        vector.add(10);
        vector.add(20);
        vector.add(30);
        vector.add(40);

        System.out.println("Vector: " + vector);

        vector.add(50);
        System.out.println("After adding: " + vector);

        vector.remove(1);
        System.out.println("After removing: " + vector);

        System.out.println("First element: " + vector.firstElement());
        System.out.println("Last element: " + vector.lastElement());
    }
}