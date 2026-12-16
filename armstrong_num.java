package placement_training_java;
import java.util.*;

public class armstrong_num {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=153;
		int temp=n;
		int sum=0;
		while(n>0) {
			int digit = n%10;
			sum=sum+(int)Math.pow(digit, 3);
			n=n/10;
		}
		if(temp==sum) {
			System.out.println("Armstrong");
		}
		else {
			System.out.println("Not armstrong");
		}

	}

}
