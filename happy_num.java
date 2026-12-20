package placement_training_java;
import java.util.*;
public class Happy_num {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=sc.nextInt();
		int temp=n;
		while(temp>0 && temp!=1 && temp!=4) {
			int sum=0;
			while(temp>0) {
				int digit=temp%10;
				sum=sum+(digit*digit);
				temp=temp/10;
			}
			temp=sum;
		}
		if(temp==1) {
			System.out.println(n+" is a happy number");
		}
		else {
			System.out.println(n+" is not a happy number");
		}
		

	}

}
