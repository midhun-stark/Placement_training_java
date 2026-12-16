package placement_training_java;

public class parallelogram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int l=4;
		int b=6;
		for(int i=1; i<=l; i++) {
			for(int j=1; j<=l-i; j++) {
				System.out.print(" ");
			}
			for(int k=1; k<=b; k++) {
				System.out.print("*");
			}
			System.out.println(" ");
		}

	}

}
