package placement_training_strings;
import java.util.regex.*;
public class String_contains_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        String s="12345";
        if(s.matches("[0-9]+")) {
        	System.out.println("Only Number found");
        }
        else {
        	System.out.println("Other characters present");
        }
	}

}
