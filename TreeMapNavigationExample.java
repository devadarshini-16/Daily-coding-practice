import java.util.*;

public class TreeMapNavigationExample {
    public static void main(String[] args) {

        TreeMap<Integer, String> students = new TreeMap<>();

        students.put(101, "Arun");
        students.put(103, "Bala");
        students.put(105, "Charan");
        students.put(107, "Deepa");
        students.put(109, "Priya");

        System.out.println("Students: " + students);

        System.out.println("First Key: " + students.firstKey());
        System.out.println("Last Key: " + students.lastKey());

        System.out.println("Lower Key of 105: " + students.lowerKey(105));
        System.out.println("Higher Key of 105: " + students.higherKey(105));

        System.out.println("Head Map: " + students.headMap(105));
        System.out.println("Tail Map: " + students.tailMap(105));
    }
}