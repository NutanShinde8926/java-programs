package arrays_2D;

import java.util.Arrays;

public class SortedArray {

    // sorts ONE row (a normal 1D array) from small to big
    public static int[] sort(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
    }

    public static void main(String[] args) {
        int arr[][] = {
                {1, 10, 7},
                {3, 20, 4},
                {5, 2, 1}
        };

        int sortedarray[] = {};

        for (int i = 0; i < arr.length; i++) {
            sortedarray = sort(arr[i]);                    // sort row i
            System.out.println(Arrays.toString(sortedarray)); // print it
        }
    }
}