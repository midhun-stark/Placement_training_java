package placement_training_java;

public class factorial_sum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=2;
		int b=3;
		int c=4;
		int fact1=1;
		int fact2=1;
		int fact3=1;
		int sum=0;
		for(int i=2; i<=a; i++) {
			fact1=fact1*i;
		}
		for(int j=2; j<=b; j++) {
			fact2=fact2*j;
		}
		for(int k=2; k<=c; k++) {
			fact3=fact3*k;
		}
		sum=fact1+fact2+fact3;
		System.out.println(sum);

	}

}
