import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class FailSafeExample {
    public static void main(String[] args) {

        CopyOnWriteArrayList<Integer> list =
                new CopyOnWriteArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        Iterator<Integer> it = list.iterator();

        while (it.hasNext()) {
            int value = it.next();

            System.out.println(value);

            if (value == 20) {
                list.add(40);
            }
        }

        System.out.println("Final List: " + list);
    }
}