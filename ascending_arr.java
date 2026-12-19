package placement_training_arrays;
import java.util.*;
public class Ascending_arr {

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
			for(int k=j+1; k<arr.length; k++) {
				if(arr[j]>arr[k]) {
					int temp=arr[j];
					arr[j]=arr[k];
					arr[k]=temp;
				}
			}
		}
		System.out.println("ascending order:");
		for(int a=0; a<arr.length; a++) {
			System.out.println(arr[a]+" ");
		}
   
	}

}
