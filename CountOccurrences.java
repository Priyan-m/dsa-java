package recall;

import java.util.HashMap;
public class CountOccurrences {
    public static void countOccurrences(int[] nums) {
        HashMap<Integer, Integer> countMap = new HashMap<>();

        // Count occurrences
        for (int num : nums) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }

        // Print occurrences
        for (int key : countMap.keySet()) {
            System.out.println(key + " -> " + countMap.get(key) + " times");
        }
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 2, 1, 3, 3, 4};
        countOccurrences(nums);
    }
}


