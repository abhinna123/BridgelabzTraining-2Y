import java.util.Scanner;

public class Problem05VolumeOfCylinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius of the cylinder: ");
        double radius = sc.nextDouble();

        System.out.print("Enter height of the cylinder: ");
        double height = sc.nextDouble();

        double volume = Math.PI * radius * radius * height;
        System.out.println("Volume of cylinder = " + volume);

        sc.close();
    }
}
