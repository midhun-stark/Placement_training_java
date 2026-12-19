package placement_training_arrays;
import java.util.*;
public class Remove_duplicate_arr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of elements in the array:");
		int n=sc.nextInt();
		int arr[]=new int[n];
		System.out.println("Enter the elements");
		for(int i=0; i<n; i++) {
			arr[i]=sc.nextInt();
		}
		for(int j=0; j<arr.length; j++) {
			boolean duplicates=false;
			for(int k=0; k<j; k++) {
				if(arr[j]==arr[k]) {
					duplicates=true;
					break;
				}
			}
			if(duplicates==false) {
				System.out.println(arr[j]);
			}

	}
	}
}
