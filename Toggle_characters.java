package placement_training_strings;
import java.util.*;
public class Toggle_characters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a word");
		String w = sc.nextLine();
		StringBuilder res = new StringBuilder();
		for(int i=0; i<w.length(); i++) {
			char ch=w.charAt(i);
			if(ch >='A' && ch <='Z') {
				res.append(Character.toLowerCase(ch));
			}
			else if(ch>='a' && ch<='z') {
				res.append(Character.toUpperCase(ch));
			}
			else {
				res.append(ch);
			}
		}
		System.out.println(res);

	}

}
