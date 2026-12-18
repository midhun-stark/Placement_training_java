package placement_training_arrays;
import java.util.*;
public class Third_largest_element_arr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of elements needed in the array:");
		int n=sc.nextInt();
		int arr[]=new int[n];
		System.out.println("Enter the elements");
		for(int i=0; i<n; i++) {
			arr[i]=sc.nextInt();
		}
		int max=0;
		int second_max=0; 
		int third_max=0;
		for(int j=0; j<arr.length;j++) {
			if(arr[j]>max) {
				third_max = second_max;
				second_max = max;
				max = arr[j];
			} 
			else if(arr[j]>third_max) {
				third_max=arr[j];
			}
		}
		System.out.println(max);
		System.out.println(second_max);
		System.out.println(third_max);

	}

}
