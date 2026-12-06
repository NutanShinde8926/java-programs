package methods;

public class PelindromeNumber {
public static boolean isPelindrome(int num) {
	int temp = num;
	int rev = 0;
	while(num>0) {
		rev = rev*10+(num%10);
		num /=10;
	}
	return temp == rev;
}
  public static void main (String[] args){
	for(int i= 100; i<=200; i++) {
		if(isPelindrome(i)) {
			System.out.println(i);
		}
	}
}

}
