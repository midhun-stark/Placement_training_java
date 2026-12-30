package placement_training_oops;
class Dad{
	double money=10000.00;
	void money() {
		System.out.println("Daddy's money is inherited to their children");
	}
}
class Child extends Dad{
	void useMoney() {
		System.out.println("Dad's "+money+" can be taken by me.");
	}
}

public class Single_inheritance_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child c =new Child();
		c.useMoney();

	}

}
