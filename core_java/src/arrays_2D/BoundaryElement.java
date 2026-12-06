package arrays_2D;

public class BoundaryElement {
public static void main(String[] args) {
int	arr[][] = {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
	int rows = arr.length;
	int columns = arr[0].length;
	int sum=0;
	
	for (int i=0;i<rows;i++) {
		for(int j=0; j<columns;j++) {
			if (i == 0 || i == rows - 1 || j == 0 || j == columns - 1) {
				sum +=arr[i][j];
			}
		}
	}
	System.out.println("sum of  boundary element:" + sum);
}
}
