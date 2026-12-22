package placement_training_strings;
import java.util.*;
public class Str_palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		StringBuffer sb = new StringBuffer("tamil");
		StringBuffer temp=new StringBuffer("");
		if(temp.reverse()==sb) {
			System.out.println(sb+" is a palindrome");
		}
		else {
			System.out.println(sb+" is not a palindrome");
		}
;
	}

}
