package methods;

public class TechNumbers {
public static int count(int num) {
	int ct=0;
	while(num>0) {
		ct++;
		num /=10;
	}
	return ct;
}
public static int power(int raise) {
	int pow=1;
	for(int i=0; i<raise; i++) {
		pow *=10;
	}
	return pow;
}
	public static boolean isTech(int num) {
		int ct = count(num);
		if(ct %2 ==1) {
			return false;
	}
	int pow = power(ct/2);
	int sh = num%pow;
	int fh = num/pow;
	int sqr = (fh+sh)*(fh+sh);
	return sqr == num;
}
public static void main(String[] args) {
	for(int i=1; i<=100000; i++) {
		if(isTech(i)) {
			System.out.println(i);
		}
	}
}
}
