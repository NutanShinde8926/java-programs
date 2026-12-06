package number_programs;
import java.util.Scanner;
 public class CountOfDigits{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A Number");
		int num = sc.nextInt();
		sc.close();
		
		int count = 0;
		while(num>0) {
			count++;
			num /=10;
		}
		System.out.println(count);
		
	}
}