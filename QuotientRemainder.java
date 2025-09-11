import java.util.Scanner;

public class QuotientRemainder {

    
    public static int[] findRemainderAndQuotient(int number, int divisor) {
        int quotient = number / divisor;    // division
        int remainder = number % divisor;   // modulus
        return new int[]{remainder, quotient};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter the first number (dividend): ");
        int number = sc.nextInt();

        System.out.print("Enter the second number (divisor): ");
        int divisor = sc.nextInt();

        // Call the method
        int[] result = findRemainderAndQuotient(number, divisor);

        // Display results
        System.out.println("The Quotient is: " + result[1]);
        System.out.println("The Remainder is: " + result[0]);

        sc.close();
    }
}
