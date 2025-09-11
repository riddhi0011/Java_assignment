import java.util.Scanner;

public class athlete {

    
    public static double main(double side1, double side2, double side3) {
        return side1 + side2 + side3;
    }

    
    public static double calculateRounds(double perimeter, double totalDistance) {
        return totalDistance / perimeter;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter side 1 of the triangular park (in meters): ");
        double side1 = sc.nextDouble();

        System.out.print("Enter side 2 of the triangular park (in meters): ");
        double side2 = sc.nextDouble();

        System.out.print("Enter side 3 of the triangular park (in meters): ");
        double side3 = sc.nextDouble();

        
        double perimeter = main(side1, side2, side3);

        
        double totalDistance = 5000.0;

        
        double rounds = calculateRounds(perimeter, totalDistance);

        
        System.out.println("The athlete must complete approximately " + rounds + " rounds to run 5 km.");

        sc.close();
    }
}
