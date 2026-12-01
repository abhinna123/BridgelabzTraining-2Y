import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Problem08LongestConsecutiveSequence {
    public static int longestConsecutive(int[] nums) {
        Set<Integer> values = new HashSet<>();
        for (int num : nums) {
            values.add(num);
        }

        int longest = 0;

        for (int num : values) {
            if (!values.contains(num - 1)) {
                int current = num;
                int length = 1;

                while (current != Integer.MAX_VALUE && values.contains(current + 1)) {
                    current++;
                    length++;
                }

                longest = Math.max(longest, length);
            }
        }
        return longest;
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

        System.out.println("Longest consecutive sequence length = " + longestConsecutive(nums));
        sc.close();
    }
}
