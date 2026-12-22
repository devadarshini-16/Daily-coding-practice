import java.util.*;

public class FrequencyCount {
    public static void main(String[] args) {

        int[] numbers = {10, 20, 10, 30, 20, 10, 40, 30};

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : numbers) {
            if (map.containsKey(num)) {
                map.put(num, map.get(num) + 1);
            } else {
                map.put(num, 1);
            }
        }

        System.out.println("Number Frequency:");

        for (int key : map.keySet()) {
            System.out.println(key + " : " + map.get(key));
        }
    }
}