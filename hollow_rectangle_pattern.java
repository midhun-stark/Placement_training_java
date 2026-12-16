package placement_training_java;

public class hollow_rectangle_pattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int l=3;
		int b=5;
		for(int i=1; i<=l; i++) {
			for(int j=1; j<=b; j++) {
				if(i==1 || i==l || j==1 || j==b) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}

	}

}
