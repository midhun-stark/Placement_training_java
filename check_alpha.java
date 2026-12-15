package placement_training_java;
import java.util.*;

public class check_alpha {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		char alpha=sc.next().charAt(0);
		if(alpha>='A' && alpha<='Z' || alpha>='a'&& alpha<='z') {
			System.out.println("The given character is an alpahbet");
		}
		else {
			System.out.println("The given character is not an alphabet");
		}
		

	}

}
