import java.util.*;

public class ForEachExample {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();

        list.add("Java");
        list.add("Python");
        list.add("C++");
        list.add("HTML");

        System.out.println("Using forEach:");

        list.forEach(x -> System.out.println(x));
    }
}