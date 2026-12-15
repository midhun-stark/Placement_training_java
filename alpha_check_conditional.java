package placement_training_java;
import java.util.*;

public class alpha_check_conditional {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		char ch = sc.next().charAt(0);
		if(ch>='A'&& ch<='Z' || ch>='a' && ch<='z') {
			System.out.println(ch+" is a alphabet");
		}
		else if(ch<='0'&& ch>='0') {
			System.out.println(ch+" is a number");
		}
		else {
			System.out.println(ch+" is a special character");
		}

	}

}
