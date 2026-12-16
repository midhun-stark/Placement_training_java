package placement_training_java;
import java.util.*;

public class calculator_condition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the operation");
		String operation = sc.nextLine();
		int a,b;
		switch(operation) {
		case "add":
			System.out.println("Enter values for a & b");
			a=sc.nextInt();
			b=sc.nextInt();
			int sum=a+b;
			System.out.println("Sum is "+sum);
			break;
		case "sub":
			System.out.println("Enter values for a & b");
			a=sc.nextInt();
			b=sc.nextInt();
			int diff=a-b;
			System.out.println("Difference is "+diff);
			break;
		case "multiply":
			System.out.println("Enter values for a & b");
			a=sc.nextInt();
			b=sc.nextInt();
			int pro=a*b;
			System.out.println("Product is "+pro);
			break;
		case "divide":
			System.out.println("Enter the values for a & b");
			a=sc.nextInt();
			b=sc.nextInt();
			int quo=a/b;
			System.out.println("Quotient is "+quo);
			break;
		default:
			System.out.println("Enter the correct operation");
			break;
		}

	}

}
