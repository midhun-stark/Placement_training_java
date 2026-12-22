package placement_training_strings;
import java.util.*;
import java.util.regex.*;
public class Anagaram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1="listen";
		String s2="silent";
		boolean found=false;
		for(int i=0; i<s1.length(); i++) {
			if(s1.length()!=s2.length()) {
				found=false;
				break;
			}
			else {
				char ch=s1.charAt(i);
				if(s1.indexOf(ch)==-1) {
					found=false;
					break;
				}
				else
				{
					found=true;
				}
			}
			}
		if(found==true) {
			System.out.println("Anagram");
		}
		else {
			System.out.println("Not anagram");
		}
				

	}

}
