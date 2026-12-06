package practice_progrmas;

public class LargestElement {
public static void main(String[] args) {
	int arr[] = {10,7,13,15,9};
	int min = arr[0];
	
	for (int  i = 1; i< arr.length;i++) {
		if(arr[i]<min) {
			min = arr[i];
		}
	}
	System.out.println("Largest element is :" + min);
	
}
}

