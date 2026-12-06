package number_programs;

public class PowerOfNumber {
public static void main(String[] args) {
	int base = 3;
	int raise = 4;
	int power = 1;
	for (int i = 0; i < raise; i++) {
		power *=base;
	}
	System.out.println(power);
}
}
