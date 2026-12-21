package placement_training_arrays;
import java.util.*;
public class Inverse_2D_arr {

	public static void main(String[] args) {
		double a=1, b=2, c=3, d=4;
		double det=(a*d)-(b-c);
		if(det==0) {
			System.out.println("No Inverse for this matrix");
		}
		else {
			System.out.println("The matrix is inverse");
			System.out.println(d/det+" "+(-b/det));
			System.out.println((-c/det)+" "+a/det);
		}
	}

}
