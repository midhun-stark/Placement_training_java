package placement_training_java;
import java.util.*;

public class leap_year_conditional {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int year;
		year=sc.nextInt();
		if(year%4==0) {
			System.out.println("Leap year");
		}
		else {
			System.out.println("not a leap year");
		}

	}

}
