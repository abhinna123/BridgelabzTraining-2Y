import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Problem10TwoSum {
    // Returns the two indices. Returns {-1, -1} if no answer exists.
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> indexMap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int needed = target - nums[i];

            if (indexMap.containsKey(needed)) {
                return new int[]{indexMap.get(needed), i};
            }

            indexMap.put(nums[i], i);
        }
        return new int[]{-1, -1};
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

        System.out.print("Enter target sum: ");
        int target = sc.nextInt();

        int[] answer = twoSum(nums, target);
        if (answer[0] == -1) {
            System.out.println("No valid pair found.");
        } else {
            System.out.println("Indices = " + Arrays.toString(answer));
            System.out.println("Values = " + nums[answer[0]] + " and " + nums[answer[1]]);
        }
        sc.close();
    }
}
