package placement_training_arrays;
import java.util.*;

public class second_smallest_element_arr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of elements needed in the array:");
		int n = sc.nextInt();
		int arr[] = new int[n];
		System.out.println("Enter the elements:");
		for(int i=0; i<n; i++) {
			arr[i]=sc.nextInt();
		}
		int min=Integer.MAX_VALUE;
		int second_min=Integer.MAX_VALUE;
		for(int j=0; j<arr.length;j++) {
			if(arr[j]<min) {
				second_min=min;
				min=arr[j];
			}
			else if(arr[j]<second_min) {
				second_min=arr[j];
			}
		}
		System.out.println(second_min);
		

	}

}
