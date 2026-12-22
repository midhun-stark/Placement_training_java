package placement_training_strings;
import java.util.*;
import java.util.regex.*;
public class Password_validate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a password");
		String p = sc.nextLine();
		if(p.matches("(?=.*[a-z])(?=.*[A-Z])(?=.*[.,@#$%&*()]).{8,}")) {
			System.out.println("valid password");
		}
		else {
			System.out.println("Invalid password");
		}
		

	}

}
