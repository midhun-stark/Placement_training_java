package placement_training_strings;
import java.util.*;
public class Title_card {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	     Scanner sc = new Scanner(System.in);
		        int t = sc.nextInt();
		        sc.nextLine(); // Move to the next line after reading t

		        while (t-- > 0) {
		            String s = sc.nextLine();
		            String[] words = s.split(" ");

		            for (int i = 0; i < words.length; i++) {
		                String w = words[i];

		                if (w.equals(w.toUpperCase())) {
		                    System.out.print(w);
		                } else {
		                    System.out.print(w.substring(0, 1).toUpperCase() + w.substring(1).toLowerCase());
		                }

		                if (i < words.length - 1) {
		                    System.out.print(" ");
		                }
		            }
		            System.out.println();
		        }
		    }
		

	}


