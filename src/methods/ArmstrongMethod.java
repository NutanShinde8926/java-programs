package methods;

public class ArmstrongMethod {
public static int count(int num) {
	int ct = 0;
	while(num > 0) {
		ct++;
		num/=10;
	}
	return ct;
}
public static int power(int base, int raise) {
	int pow = 1;
	for(int i=0; i< raise;i++) {
		pow *=base;
	}
	return pow;
}
public static void isArmstrong(int num) {
	int temp = num;
	int ct = count(num);
	int sum = 0;
	while (num>0) {
		int ld = num%10;
		int p =power (ld,ct);
		sum +=p;
		num /=10;
	}
	System.out.println(sum +", "+temp);
	if(temp ==sum) {
		System.out.println("Armstrong");
	}else {
		System.out.println("not Armstrong");
	}
}
public static void main(String[] args) {
	int num = 153;
	isArmstrong(num);
}
}
