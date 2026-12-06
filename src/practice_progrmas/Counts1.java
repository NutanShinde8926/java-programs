package practice_progrmas;
import java.util.Scanner;
public class Counts1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number(-1 to stop)");
		int num = sc.nextInt();
		
		while(num !=-1) {
		 int count = 0;
		
			 while(num>0) {
				 count++;
				 num /=10;
			 }
			 System.out.println("Sum of digit = "+ count);
			 System.out.println("Enter a numner(-1 to stop)");
			 num = sc.nextInt();	
		}
		sc.close();
	}

}
