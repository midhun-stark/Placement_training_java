package placement_training_arrays;
import java.util.*;
public class seperate_odd_even_arr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner (System.in);
		System.out.println("Print the number of elements needed in the array:");
		int n = sc.nextInt();
		int arr[]=new int[n];
		System.out.println("Enter the elements:");
		for(int i=0; i<n; i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("Even");
		for(int a=0;a<arr.length;a++) {
			if(arr[a]%2==0) {
				System.out.println(arr[a]);
			}
		}
		System.out.println("Odd");
		for(int b=0;b<arr.length; b++) {
			if(arr[b]%2!=0) {
				System.out.println(arr[b]);
			}
		}

	}

}
