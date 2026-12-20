package placement_training_java;
import java.util.*;
public class Strong_num {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=sc.nextInt();
		int temp=n;
		int digit=0;
		int sum=0;
		while(temp>0) {
			digit=temp%10;
			int fact=1;
			for(int i=1; i<=digit; i++) {
				fact=fact*i;		
			}
			sum+=fact;
			temp=temp/10;
		}
		if(n==sum) {
			System.out.println(n+" is a strong number");
		}
		else {
			System.out.println(n+" is not a strong number");
		}

	}

}
