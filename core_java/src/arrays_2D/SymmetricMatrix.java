package arrays_2D;

public class SymmetricMatrix {
    public static void main(String[] args) {
//        int arr[][] = {{1, 2, 3}, {2, 5, 6}, {3, 6, 9}};
        int arr[][] = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        boolean sym = true;

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] != arr[j][i]) {
                    sym = false;
                }
            }
        }

        if (sym) {
            System.out.println("symmetric matrix");
        } else {
            System.out.println("Asymmetric matrix");
        }
    }
}