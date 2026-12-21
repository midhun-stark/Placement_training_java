package placement_training_arrays;
import java.util.*;
public class Sum_of_diagonals_2D {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        int c=sc.nextInt();
        int sum=0;
        int arr[][]=new int[r][c];
        for(int i=0; i<r; i++) {
        	for(int j=0; j<c; j++) {
        		arr[i][j]=sc.nextInt();
        	}
        }
        for(int i=0; i<r;i++) {
        	sum+=arr[i][i];
        }
        System.out.println(sum);
	}

}
