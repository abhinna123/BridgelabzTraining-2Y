import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Problem07PairWithGivenSum {
    public static boolean hasPair(int[] nums, int target) {
        Set<Integer> seen = new HashSet<>();

        for (int value : nums) {
            int needed = target - value;
            if (seen.contains(needed)) {
                System.out.println("Pair found: " + needed + " and " + value);
                return true;
            }
            seen.add(value);
        }
        return false;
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

        if (!hasPair(nums, target)) {
            System.out.println("No pair found.");
        }
        sc.close();
    }
}
