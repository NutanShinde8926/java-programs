package number_programs;

public class LCMOfTwoNumbers {
public static void main(String[] args) {
	int n1 = 3;
	int n2 = 5;
	int large = n1>n2? n1:n2;
	while(true) {
		if(large%n1 ==0 && large%n2==0) {	
			System.out.println(large);
			   break;
		}	
		large++;
	}
}
}
