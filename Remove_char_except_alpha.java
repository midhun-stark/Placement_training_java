package placement_training_strings;
import java.util.regex.*;
import java.util.*;
public class Remove_char_except_alpha {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a word");
		String w=sc.nextLine();
		String result = w.replaceAll("[^A-Za-z]","");
		System.out.println(result);

	}

}
