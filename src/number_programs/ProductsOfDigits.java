package number_programs;
import java.util.Scanner;
public class ProductsOfDigits {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);
System.out.println("Enter a number");
int num = scanner.nextInt();
scanner.close();
int prod = 1;
while(num>0) {
int ld =num%10;
prod *=ld;
num /=10;
}
System.out.println(prod);
}
}
