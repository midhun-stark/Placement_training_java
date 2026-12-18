package placement_training_arrays;
import java.util.*;
public class find_duplicate_elements_arr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner (System.in);
		System.out.println("Print the number of elements needed in the array:");
		int n = sc.nextInt();
		int arr[]=new int[n];
		int duplicate=0;
		System.out.println("Enter the elements:");
		for(int i=0; i<n; i++) {
			arr[i]=sc.nextInt();
		}
		for(int j=0; j<arr.length-1; j++) {
			if(arr[j]==arr[j+1]) {
				duplicate=arr[j+1];
			}
		}
		System.out.println(duplicate);

	}

}
