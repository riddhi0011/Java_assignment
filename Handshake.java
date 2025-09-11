import java.util.Scanner;

public class Handshake {

   
    public static int main(int n) {
        return (n * (n - 1)) / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter the number of students: ");
        int n = sc.nextInt();

        
        int maxHandshakes = main(n);

        
        System.out.println("The maximum number of possible handshakes is: " + maxHandshakes);

        sc.close();
    }
}


