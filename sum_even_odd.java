package placement_training_java;

public class sum_odd_even {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=10;
		int even_sum=0;
		int odd_sum=0;
		for(int i=1; i<=n; i++) {
			if(i%2==0) {
				even_sum=even_sum+i;
			}
		}
		for(int j=1; j<=n; j++) {
			if(j%2!=0) {
				odd_sum=odd_sum+j;
			}
		}
		System.out.println(even_sum);
		System.out.println(odd_sum);

	}

}
