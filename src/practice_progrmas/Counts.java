package practice_progrmas;
import java.util.Scanner;
public class Counts {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number(00 to stop)");
		int num = sc.nextInt();
		
		while( num != 00) {
			int count = 0;
			
			while(num>0) {
				count++;
				num/=10;
			}
			System.out.println(count);
			System.out.println("Enter a number(00 to stop)");
			num = sc.nextInt();
		}
		sc.close();
				
	}

}
