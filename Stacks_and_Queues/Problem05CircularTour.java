import java.util.Scanner;

public class Problem05CircularTour {
    // Returns the starting pump index, or -1 if a complete tour is impossible.
    public static int findStartingPoint(int[] petrol, int[] distance) {
        int totalSurplus = 0;
        int currentSurplus = 0;
        int start = 0;

        for (int i = 0; i < petrol.length; i++) {
            int difference = petrol[i] - distance[i];
            totalSurplus += difference;
            currentSurplus += difference;

            if (currentSurplus < 0) {
                start = i + 1;
                currentSurplus = 0;
            }
        }

        return totalSurplus >= 0 && start < petrol.length ? start : -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of petrol pumps: ");
        int n = sc.nextInt();
        int[] petrol = new int[n];
        int[] distance = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Petrol at pump " + i + ": ");
            petrol[i] = sc.nextInt();
            System.out.print("Distance to next pump from pump " + i + ": ");
            distance[i] = sc.nextInt();
        }

        int start = findStartingPoint(petrol, distance);
        if (start == -1) {
            System.out.println("A complete circular tour is not possible.");
        } else {
            System.out.println("Starting pump index (0-based) = " + start);
        }
        sc.close();
    }
}
