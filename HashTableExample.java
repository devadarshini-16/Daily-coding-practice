import java.util.*;

public class HashtableExample {
    public static void main(String[] args) {

        Hashtable<Integer, String> table = new Hashtable<>();

        table.put(101, "Java");
        table.put(102, "Python");
        table.put(103, "SQL");
        table.put(104, "HTML");

        System.out.println("Hashtable: " + table);

        System.out.println("Get value: " + table.get(102));

        table.put(102, "C++");
        System.out.println("After update: " + table);

        table.remove(103);
        System.out.println("After remove: " + table);

        System.out.println("Contains key 101: " + table.containsKey(101));
    }
}