import java.util.*;

public class LinkedHashMapExample {
    public static void main(String[] args) {

        LinkedHashMap<Integer, String> map = new LinkedHashMap<>();

        map.put(103, "Java");
        map.put(101, "Python");
        map.put(102, "SQL");
        map.put(104, "HTML");

        System.out.println("LinkedHashMap: " + map);

        map.put(102, "C++");
        System.out.println("After update: " + map);

        map.remove(103);
        System.out.println("After remove: " + map);

        System.out.println("Get value: " + map.get(101));
    }
}