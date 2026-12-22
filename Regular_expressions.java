package placement_training_strings;
import java.util.regex.*;
public class Regular_expressions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s ="Hello123";
		Pattern p = Pattern.compile("[0-9]+");
		Matcher m=p.matcher(s);
        if(m.find()) {
        	System.out.println("true");
        }
        else {
        	System.out.println("false");
        }
	}

}
