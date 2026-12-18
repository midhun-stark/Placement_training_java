package placement_training_arrays;
import java.util.*;
public class Smallest_element_single_traversal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner (System.in);
		System.out.println("Print the number of elements needed in the array:");
		int n = sc.nextInt();
		int arr[]=new int[n];
		int max=0; 
		int min=Integer.MAX_VALUE;
		System.out.println("Enter the elements:");
		for(int i=0; i<n; i++) {
			arr[i]=sc.nextInt();
		}
		for(int a=0; a<arr.length;a++) {
			if(arr[a]>max) {
				max=arr[a];
			}
			if(arr[a]<min) {
				min=arr[a];
			}
		}
		System.out.println("max: "+max);
		System.out.println("min: "+min);

	}

}
