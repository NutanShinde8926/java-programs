package number_programs;

public class PrimeNumbers {
public static void main(String[] args) {
	int num = 12;
	int ct = 0;
	for (int i =2; i<num/2; i++) {
		if(num %i==0) {
			ct++;
		}
	}
	if(ct ==0) {
		System.out.println("Prime Number");
	}else {
		System.out.println("Composite");
	}
}

}
