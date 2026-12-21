package placement_training_arrays;
import java.util.*;
public class Sparse_matrix_2D_arr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int r=sc.nextInt();
		int c=sc.nextInt();
		int total_element=0;
		int zero_elements=0;
		int arr[][]=new int [r][c];
		for(int i=0; i<r; i++){
			for(int j=0; j<c; j++) {
				arr[i][j]=sc.nextInt();
			}
			
		}
		for(int i=0; i<arr.length; i++) {
			for(int j=0; j<arr[i].length; j++) {
				total_element++;
				if(arr[i][j]==0) {
					zero_elements++;
			}
			}
		}
		if(zero_elements>total_element/2) {
			System.out.println("Sparse matrix");
		}
		else {
			System.out.println("Not sparse matrix");
		}

	}

}
