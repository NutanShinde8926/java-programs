package arrays_2D;

public class IdentityMatrix {

    public static boolean isIdentity(int arr[][]) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (i == j) {
                    if (arr[i][j] != 1) {
                        return false;      // diagonal must be 1
                    }
                } else {
                    if (arr[i][j] != 0) {
                        return false;      // everything else must be 0
                    }
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int arr[][] = {{1, 0, 0}, {0, 1, 0}, {0, 0, 1}};
        if (isIdentity(arr)) {
            System.out.println("yes");
        } else {
            System.out.println("No");
        }
    }
}