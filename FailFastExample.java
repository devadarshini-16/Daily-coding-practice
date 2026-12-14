import java.util.*;

public class FailFastExample {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        Iterator<Integer> it = list.iterator();

        while (it.hasNext()) {
            int value = it.next();

            System.out.println(value);

            if (value == 20) {
                list.add(50);
            }
        }
    }
}