package placement_training_java;
import java.util.*;

public class prime_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int temp=0;
		for(int i=2; i<n; i++) {
			if(n%i==0) {
				temp++;
				break;
			}
		}
		if(temp==0 && n>1) {
			System.out.println("Prime");
		}
		else {
			System.out.println("Not prime");
		}

	}

}
