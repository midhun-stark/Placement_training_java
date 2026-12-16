package placement_training_java;
import java.util.*;

public class multiplication_tables {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number to find it's table");
		int n =sc.nextInt();
		for(int i=1; i<=12; i++) {
			System.out.println(i+"*"+n+"="+i*n);
		}

	}

}
