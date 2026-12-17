import java.util.*;

public class FrequencyCountUsingHashMap {
    public static void main(String[] args) {

        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("Apple");
        fruits.add("Mango");
        fruits.add("Apple");
        fruits.add("Orange");
        fruits.add("Mango");
        fruits.add("Apple");

        HashMap<String, Integer> frequency = new HashMap<>();

        for (String fruit : fruits) {

            frequency.put(
                fruit,
                frequency.getOrDefault(fruit, 0) + 1
            );
        }

        System.out.println("Fruit Frequency: " + frequency);
    }
}