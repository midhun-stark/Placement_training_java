package placement_training_arrays;
import java.util.*;
public class Array_2D {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of rows needed:");
		int r=sc.nextInt();
		System.out.println("Enter the number of columns needed:");
		int c=sc.nextInt();
		int arr[][]=new int[r][c];
		System.out.println("Enter the elements");
		for(int i=0; i<r; i++) {
			for(int j=0; j<c; j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		for(int a=0; a<r; a++) {
			System.out.println();
			for(int b=0; b<c; b++) {
				System.out.print(arr[a][b]+" ");
			}
		}

	}

}
