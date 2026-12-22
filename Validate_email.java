package placement_training_strings;
import java.util.*;
import java.util.regex.*;
public class Validate_email {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a email address");
		String em = sc.nextLine();
		if(em.matches("[a-z0-9._@]+")) {
			System.out.println("It is a email address");
		}
		else {
			System.out.println("Its is not a email address");
		}

	}

}
