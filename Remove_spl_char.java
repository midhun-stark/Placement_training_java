package placement_training_strings;
import java.util.regex.*;
public class Remove_spl_char {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        String s = "Midhun@4566";
        String result = s.replaceAll("[^a-zA-Z0-9]","");
        System.out.println(result);
	}

}
