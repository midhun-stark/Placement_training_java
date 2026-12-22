package placement_training_strings;
import java.util.regex.*;
import java.util.*;
public class Validate_10_digit_mobile_num {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter mobile number");
		String n = sc.nextLine();
		if(n.matches("[0-9{10}]+")) {
			System.out.println("It is a mobile number");
		}
		else {
			System.out.println("Its is not a mobile numebr");
		}
		

	}

}
