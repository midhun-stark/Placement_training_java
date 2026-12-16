package placement_training_java;
import java.util.*;

public class fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int a = 0;
		int b = 1;
		int fibo = 0;

		for (int i = 1; i <=n; i++) {
			System.out.print(a + " "); // Print 'a' inside the loop
			fibo = a + b;
			a = b;
			b = fibo;
		}
		

	}

}
