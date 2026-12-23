package placement_training_strings;
import java.util.*;
import java.util.regex.*;

public class Pangram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enetr a sentence");
		String s = sc.nextLine();
		s=s.toLowerCase();
		boolean pangram=true;
		for(char ch='a'; ch<='z'; ch++) {
			if(s.indexOf(ch)==-1) {
				pangram=false;
				break;
			}
		}
		if(pangram==true) {
			System.out.println("It is a pangram");
		}
		else {
			System.out.println("Not a pangram");
		}
		
		
		

	}

}
