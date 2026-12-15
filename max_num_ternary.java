package placement_training_java;
import java.util.*;


public class max_num {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a,b,c;
		System.out.println("Enter 3 numbers:");
		a=sc.nextInt();
		b=sc.nextInt();
		c=sc.nextInt();
		int max = (a>b) ? a:b;
		max= (max>c)? a:c;
		System.out.println("The greatest number is :"+max);

	}

}
