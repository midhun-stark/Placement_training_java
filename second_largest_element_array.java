package placement_training_arrays;
import java.util.*;

public class Second_largest_element_arr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int max=0;
		int second_max=0;
		System.out.println("Enter the maximum number of elements in this array:");
		int n = sc.nextInt();
		int arr[]=new int[n];
		System.out.println("Enter the array values");
		for(int i=0; i<n; i++) {
			arr[i]=sc.nextInt();
			}
		for(int j=0; j<arr.length; j++) {
			if(arr[j]>max) {
				second_max=max;
				max=arr[j];
			}
			else if(arr[j]<second_max) {
				second_max=arr[j];
			}
		}
		System.out.println(second_max);
		

	}

}
