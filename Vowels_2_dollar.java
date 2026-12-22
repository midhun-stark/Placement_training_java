package placement_training_strings;

public class Vowels_2_dollar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        String w = "apple";
        String result="";
        for(int i=0; i<w.length(); i++) {
        	char ch=w.charAt(i);
        	if(ch=='A' ||ch=='A' ||ch=='E'||ch=='I'||ch=='O'||ch=='U'|| ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
        		result+="$"; 
        	}
        	else {
        		result+=ch;
        	}
        }
        System.out.println(result);
	}

}
/*
 * String s="Hello";
 * String result=s.replaceAll("[aeiouAEIOU]","$");
 * Sysytem.out.println(result);
 * */
