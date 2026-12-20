package placement_training_java;
import java.util.*;
public class Kaprekar_num {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number:");
		int n=sc.nextInt();
		int temp=n;
		int n_pow=(int)Math.pow(n, 2);
		int digits=0;
		System.out.println("The power of "+n+" is "+n_pow);
		while(temp>0) {
			digits++;
			temp=temp/10;
		}
		int divisor=1;
		for(int i=0; i<digits; i++) {
			divisor=divisor*10;
		}
			int left_part=n_pow/divisor;
			int right_part=n_pow%divisor;
			
			System.out.println(left_part);
			System.out.println(right_part);
			if(left_part+right_part==n) {
				System.out.println(n+" is a Kaprekar number");
			}
			else {
				System.out.println(n+" is not a Kaprekar number");
			}	
	}

}
