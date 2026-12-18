package placement_training_arrays;
import java.util.*;

public class averge_arr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Print the number of elements needed in the array:");
		int n = sc.nextInt();
		int arr[]=new int[n];
		int sum=0;
		System.out.println("Enter the elements:");
		for(int i=0; i<n; i++) {
			arr[i]=sc.nextInt();
		}
		for(int j=0; j<arr.length; j++) {
			sum+=arr[j];
		}
		int avg=sum/n;
		System.out.println("The average of the array is: "+avg);
		

	}

}
