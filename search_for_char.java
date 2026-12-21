package placement_training_strings;

public class Search_for_char {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		boolean found=false;
        String s="Hell answers to me!";
        char ch='a';
        for(int i=0; i<s.length(); i++) {
        	if(s.charAt(i)==ch) {
        		found=true;
        		break;
        	}
        }
        if(found==true) {
        	System.out.println("Found!");
        }
        else {
        	System.out.println("not found!");
        }
	}

}
