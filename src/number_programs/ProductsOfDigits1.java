package number_programs;
import java.util.Scanner;

public class ProductsOfDigits1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number (-1 to stop)");
        int num = scanner.nextInt();

        while (num != -1) {          // keep going until the user types -1
            int prod = 1;
            while (num > 0) {
                int ld = num % 10;
                prod *= ld;
                num /= 10;
            }
            System.out.println(prod);

            System.out.println("Enter a number (-1 to stop)");
            num = scanner.nextInt();  // ask again for the next round
        }

        scanner.close();              // only once, after the loop ends
    }
}