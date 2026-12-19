package placement_training_arrays;
import java.util.*;
public class Left_rotation_arr {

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
		System.out.println("How many times do you want to rotate elements to left?");
		int l=sc.nextInt();
		System.out.println();
		for(int j=1; j<=l; j++) {
			int first=arr[0];
			for(int a=0; a<n-1; a++) {
				arr[a]=arr[a+1];
			}
			arr[n-1]=first;
		}
		for(int b=0; b<n; b++) {
			System.out.println(arr[b]);
		}

	}

}
