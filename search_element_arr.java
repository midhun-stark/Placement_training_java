package placement_training_arrays;
import java.util.*;
public class Search_element {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter no. of elements required");
		int n=sc.nextInt();
		int arr[]=new int[n];
		boolean found=false;
		System.out.println("enter the elements");
		for(int i=0; i<n; i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("Enter the elemenr to be found");
		int x=sc.nextInt();
		for(int i=0; i<arr.length; i++) {
			if(arr[i]==x) {
				found=true;
				break;
			}
		}
		if(found==true) {
			System.out.println("found");
		}
		else {
			System.out.println("not found");
		}

	}

}
