package placement_training_java;
import java.util.*;


public class print_even_num_for_loop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number that youb want to find the odd and even number sin between :");
		int n=sc.nextInt();
		for(int i=1; i<=n; i++) {
			if(i%2==0) {
				System.out.println("even numbers :"+i);
			}
		}
		for(int j=1; j<=n; j++) {
			if(j%2!=0) {
				System.out.println("odd numbers: "+j);
			}
		}

	}

}
