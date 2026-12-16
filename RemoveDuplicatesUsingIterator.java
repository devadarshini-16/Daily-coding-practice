import java.util.*;

public class RemoveDuplicatesUsingIterator {
    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Java");
        names.add("Python");
        names.add("Java");
        names.add("SQL");
        names.add("Python");
        names.add("C");

        HashSet<String> seen = new HashSet<>();

        Iterator<String> it = names.iterator();

        while (it.hasNext()) {
            String value = it.next();

            if (!seen.add(value)) {
                it.remove();
            }
        }

        System.out.println("After Removing Duplicates: " + names);
    }
}