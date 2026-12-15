package placement_training_java;
import java.util.*;

public class form_triangle_conditional {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a,b,c;
		a=sc.nextInt();
		b=sc.nextInt();
		c=sc.nextInt();
		if(a+b>c) {
			System.out.println("These sides form a triangle");
		}
		else {
			System.out.println("They do not forma triangle");
		}

	}

}
