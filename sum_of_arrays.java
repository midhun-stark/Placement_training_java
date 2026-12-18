package placement_training_arrays;
import java.util.*;

public class Sum_of_arrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int sum=0;
		int arr[]=new int[5];
		System.out.println("enter 5 elements");
		for(int i=0; i<arr.length; i++) {
			arr[i]=sc.nextInt();
		}
		for(int j=0; j<arr.length; j++) {
			System.out.print(arr[j]);
		}
		System.out.println();
		for(int k=0; k<arr.length; k++) {
			sum=sum+arr[k];
		}
		System.out.println(sum);
		

	}

}





