package placement_training_strings;
import java.util.regex.*;
public class Vowels_2_dollar_inbuild {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Hello";
		  String result_vow=s.replaceAll("[aeiouAEIOU]","\\$");
		  System.out.println(result_vow);
		  String result_con=s.replace("[^aeiouAEIOU]","\\#");
		  System.out.println(result_con);
		  
	}

}
