package placement_training_arrays;
import java.util.*;

public class max_num_arrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the maximum number of elements in this array:");
		int n = sc.nextInt();
		int arr[]=new int[n];
		System.out.println("Enter the array values");
		for(int i=0; i<n; i++) {
			arr[i]=sc.nextInt();
			}
		int max=arr[0];
		for(int j=0; j<arr.length; j++) {
			if(arr[j]>max) {
				max=arr[j];
			}
		}
		System.out.println("max number is : "+max);

	}

}
