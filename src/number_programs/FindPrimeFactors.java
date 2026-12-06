package number_programs;

public class FindPrimeFactors {
public static void main(String[] args) {
	int num  = 12;
	for (int i = 2; i <= num; i++) {
		if(num %i ==0) {
			int ct =0;
			for (int j= 2; j<= i/2; j++) {
				if(i % j ==0) {
					ct++;
				}
			}
			if(ct == 0) {
				System.out.println(i);  
			}
		}
	}
}
}
