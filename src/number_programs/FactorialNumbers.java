package number_programs;

public class FactorialNumbers {
public static void main(String[] args) {
	int num = 8;
	long fact = 1;
	while(num > 0) {
		fact *=num;
		num--;
	}
System.out.println(fact);
}
}
