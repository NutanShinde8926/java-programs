package practice_progrmas;
import java.util.Scanner;
public class ArrayDemo {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size");
		int size = sc.nextInt();
		
		int arr[] = new int[size];
		System.out.println("Enter Array Element");
		for(int i =0; i< arr.length;i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("Array Element are :");
		for(int i=0; i<arr.length;i++) {
			System.out.print(arr[i] + " ");
		}
		sc.close();
	}
	};