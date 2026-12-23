import java.util.*;

public class ReverseArrayList {
    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        System.out.println("Original List: " + numbers);

        Collections.reverse(numbers);

        System.out.println("Reversed List: " + numbers);
    }
}