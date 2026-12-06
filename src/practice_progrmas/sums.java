package practice_progrmas;
import java.util.Scanner;
public class sums{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number(-1 to stop)");
		int num = sc.nextInt();
		
		while(num !=-1) {
			int sum = 0;
			
			while(num>0) {
				int ld = num%10;
				sum +=ld;
				num/=10;
			}
			System.out.println("Sum of digits:" + sum);
			System.out.println("Enter a number(-1 to stop)");
			num = sc.nextInt();
		}
		sc.close();
	}
}