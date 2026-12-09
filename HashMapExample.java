import java.util.*;

public class HashMapExample {
    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();

        map.put(101, "Java");
        map.put(102, "Python");
        map.put(103, "SQL");
        map.put(104, "HTML");

        System.out.println("HashMap: " + map);

        System.out.println("Get value: " + map.get(102));

        map.put(102, "C++");
        System.out.println("After update: " + map);

        map.remove(103);
        System.out.println("After remove: " + map);

        System.out.println("Contains key 101: " + map.containsKey(101));
    }
}