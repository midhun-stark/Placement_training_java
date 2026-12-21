package placement_training_strings;

public class Select_char_from_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        String str = "Midhun";
        System.out.println(str.charAt(2));
        String str_2 = "vanakkam da mapla";
        System.out.println(str_2.substring(0,8));
        System.out.println(str_2.indexOf("mapla"));
        String arr[]=str_2.split(" ");
        for(int i=0; i<arr.length; i++) {
        	System.out.println(arr[i]);
        }
        String str_3=new String("Vanakkam");
        String str_4=new String("Vanakkam");
        System.out.println(str_3==str_4);
        System.out.println(str_3.equals(str_4));
	}

}
