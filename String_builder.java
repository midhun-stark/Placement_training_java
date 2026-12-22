package placement_training_strings;

public class String_builder {

	public static void main(String[] args) {
		//Strings are immutable. But String Builder class helps to make the string mutable without providing any new class or variable.
        StringBuilder sb= new StringBuilder("Hello");
        sb.append("Java");
        System.out.println(sb);
        /*insert() - insert characters
         replace() -replace characters
         reverse() - reverse strings*/
	}

}
