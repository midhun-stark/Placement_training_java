package placement_training_strings;

public class String_buffer {

	public static void main(String[] args) {
		/*StringBuffer is a class used to modify a string of the same object.*/
        StringBuffer sb = new StringBuffer("Vanakkam");
        sb.append("da");
        System.out.println(sb);
        sb.insert(10, "mapla");
        System.out.println(sb);
}

}
