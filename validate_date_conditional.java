package placement_training_java;
import java.util.*;

public class validate_date_conditional {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int day,month,year;
		day=sc.nextInt();
		month=sc.nextInt();
		year=sc.nextInt();
		if(day>0 && day<=31 || day>0 && day<=30 && month>0 && month<=12 && year>0 && year<=9999) {
			System.out.println(day+"/"+month+"/"+year);
			System.out.println("valid date format");
		}
		else {
			System.out.println("Invalid date format");
		}

	}

}
s