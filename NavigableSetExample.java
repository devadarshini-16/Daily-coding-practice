import java.util.*;

public class NavigableSetExample {
    public static void main(String[] args) {

        NavigableSet<Integer> numbers = new TreeSet<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        System.out.println("Set: " + numbers);

        System.out.println("Lower than 30: " + numbers.lower(30));
        System.out.println("Higher than 30: " + numbers.higher(30));

        System.out.println("Floor of 35: " + numbers.floor(35));
        System.out.println("Ceiling of 35: " + numbers.ceiling(35));

        System.out.println("Descending Order: " + numbers.descendingSet());
    }
}