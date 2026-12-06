import java.util.*;

class ArrayListExample {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        System.out.println("Original List: " + list);

        list.remove(1);

        System.out.println("After Removing: " + list);

        list.add(1, 50);

        System.out.println("After Adding: " + list);

        Collections.sort(list);

        System.out.println("Sorted List: " + list);
    }
}