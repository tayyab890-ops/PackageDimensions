import java.util.Scanner;

public class FindDimensions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter item size in cm: ");
        
        double size = 0;
        try {
            size = sc.nextDouble();
        } catch (Exception e) {
            System.out.println("Invalid input! Enter a number.");
            return; // Exit the program if input is invalid
        }

        double length = size * 2, width = size * 1.5, height = size * 1.2;
        System.out.println("Package Dimensions: " + length + " x " + width + " x " + height);
        sc.close();
    }
}
