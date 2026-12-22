package placement_training_strings;
import java.util.*;
import java.util.regex.*;
public class Remove_duplicates_str {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s ="Programming";
		String result="";
		for(int i=0; i<s.length(); i++) {
			char ch=s.charAt(i);
			if(result.indexOf(ch)==-1) {
				result+=ch;
			}
		}
		System.out.println(result);

	}

}
