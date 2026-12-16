package placement_training_java;
import java.util.*;

public class palindrome_num {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=121;
		int temp=num;
		int rev=0;
		while(num>0) {
			int digit = num%10;
			rev=rev*10+digit;
			num=num/10;
		}
		if(rev==temp) {
			System.out.println("Palindrome");
		}
		else {
			System.out.println("Not a palindrome");
		}

	}

}
