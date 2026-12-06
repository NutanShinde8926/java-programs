package methods;

public class AutomorphicNumbers {
public static int count(int num) {
	int ct = 0;
	while(num>0) {
		ct++;
		num/=10;
	}
	return ct;
}
public static int power (int raise) {
	int pow = 1;
	for(int i = 0; i < raise; i++) {
		pow *=10;
	}
	return pow;
}
public static boolean isAuto(int num) {
	int sqr = num*num;
	int ct = count(num);
	int ld = sqr%power(ct);
	return num ==ld;
}
public static void main(String[] args) {
	for(int i=1; i<100000; i++) {
		if(isAuto(i)) {
			System.out.println(i);
		}
	}
}
}
