package placement_training_arrays;

import java.util.Scanner;

public class reverse_arr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the maximum number of elements in thius array:");
		int n = sc.nextInt();
		int arr[]=new int[n];
		System.out.println("Enter the array values");
		for(int i=0; i<n; i++) {
			arr[i]=sc.nextInt();
			}
		for(int j=arr.length-1; j>=0; j--) {
			System.out.println(arr[j]);
		}

	}

}
