package placement_training_java;
import java.util.*;

public class factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int fact=1;
		for(int i=2; i<=n; i++) {
			fact=fact*i;
		}
		System.out.println(fact);

	}

}
