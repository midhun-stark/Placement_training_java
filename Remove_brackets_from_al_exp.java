package placement_training_strings;
import java.util.regex.*;
import java.util.*;
public class Remove_brackets_from_al_exp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a algebric expression");
		String exp=sc.nextLine();
		String result = exp.replaceAll("[^a-zA-Z0-9+*/-]", "");
		System.out.println(result);

	}

}
