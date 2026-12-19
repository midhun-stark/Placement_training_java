package placement_training_arrays;
import java.util.*;
public class Matrix_subraction_2D_arr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of rows needed:");
		int r=sc.nextInt();
		System.out.println("Enter the number of columns needed:");
		int c=sc.nextInt();
		int a[][]=new int[r][c];
		int b[][]=new int[r][c];
		int difference[][]=new int[r][c];
		System.out.println("Enter elements for 1st matrix");
		for(int i=0; i<r; i++) {
			for(int j=0; j<c; j++) {
				a[i][j]=sc.nextInt();
			}
		}
		System.out.println("Enter elements for 2nd matrix");
		for(int i=0; i<r; i++) {
			for(int j=0; j<c; j++) {
				b[i][j]=sc.nextInt();
			}
		}
		for(int i=0; i<r; i++) {
			for(int j=0; j<c; j++) {
				difference[i][j]=a[i][j]-b[i][j];
			}
		}
		System.out.println("Difference  of two matrices are");
		for(int i=0; i<r; i++) {
			System.out.println();
			for(int j=0; j<c; j++) {
				System.out.print(difference[i][j]+" ");
			}
		}
		


	}

}
