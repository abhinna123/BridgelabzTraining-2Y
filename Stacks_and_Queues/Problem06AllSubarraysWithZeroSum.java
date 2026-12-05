import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Problem06AllSubarraysWithZeroSum {
    public static void printZeroSumSubarrays(int[] nums) {
        Map<Long, List<Integer>> prefixIndices = new HashMap<>();
        prefixIndices.put(0L, new ArrayList<>());

        long prefixSum = 0;
        boolean found = false;

        for (int i = 0; i < nums.length; i++) {
            prefixSum += nums[i];

            if (prefixIndices.containsKey(prefixSum)) {
                for (int previousIndex : prefixIndices.get(prefixSum)) {
                    System.out.println("Subarray from index " + (previousIndex + 1)
                            + " to " + i);
                    found = true;
                }
            }

            prefixIndices.computeIfAbsent(prefixSum, key -> new ArrayList<>()).add(i);
        }

        if (!found) {
            System.out.println("No zero-sum subarray found.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] nums = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        printZeroSumSubarrays(nums);
        sc.close();
    }
}
