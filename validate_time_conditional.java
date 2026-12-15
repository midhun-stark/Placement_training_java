package placement_training_java;
import java.util.*;

public class validate_time {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int hours,mins;
		hours=sc.nextInt();
		mins=sc.nextInt();
		if(hours>=0 || hours>=24 && mins>=0 || mins<=59) {
			System.out.println(hours+":"+mins);
			System.out.println("valid time format");
		}
		else {
			System.out.println("Invalid time format");
		}
		

	}

}
