package placement_training_strings;
import java.util.*;
import java.util.regex.*;
public class Capitalize_first_last_char {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string");
		String w=sc.nextLine();
		String result="";
		for(int i=0; i<w.length(); i++) {
			char ch=w.charAt(i);
			if(i==0 || i==w.length()-1) {
				result+=Character.toUpperCase(ch);
			}
			else {
				result+=ch;
			}
		}
		System.out.println(result);
		
		

	}

}
