import java.util.*;

public class TopKFrequentElements {
    public static void main(String[] args) {

        int[] arr = {1, 1, 1, 2, 2, 3};

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<Integer> pq =
                new PriorityQueue<>(
                    (a, b) -> map.get(b) - map.get(a)
                );

        for (int key : map.keySet()) {
            pq.add(key);
        }

        int k = 2;

        System.out.println("Top " + k + " Frequent Elements:");

        for (int i = 0; i < k; i++) {
            System.out.println(pq.poll());
        }
    }
}