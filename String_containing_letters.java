package placement_training_strings;
import java.util.regex.*;
public class String_containing_letters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        String s ="Midhun";
        if(s.matches("[a-zA-Z]+")) {
        	System.out.println("Characters found");
        }
        else {
        	System.out.println("Someone else is there");
        }
	}

}
