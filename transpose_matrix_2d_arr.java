package placement_training_arrays;
import java.util.*;
public class Transpose_2D_arr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter no rows required:");
		int r = sc.nextInt();
		System.out.println("Enter no columns required:");
		int c = sc.nextInt();
        int arr[][] = new int[r][c];
        System.out.println("Enter the elements:");
        for(int i=0; i<r; i++) {
        	for(int j=0; j<c; j++) {
        		arr[i][j]=sc.nextInt();
        	}
        }
        System.out.println("Transposed matrix:");
    	for(int a=0; a<r; a++) {
    		System.out.println();
    		for(int b=0; b<c; b++) {
    			System.out.print(arr[b][a]);
    		}
    	}
	}

}
