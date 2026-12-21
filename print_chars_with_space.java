package placement_training_strings;
import java.util.*;
public class Print_chars_with_space {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a word");
        String w=sc.nextLine();
        for(int i=0; i<w.length(); i++) {
        	System.out.print(w.charAt(i)+" ");
        }
	}

}
