package placement_training_oops;
class GrandParent{
	double land_in_acres=3;
	void Property() {
		System.out.println("This prpoerty is inherited to my upcoming generations.");
	}
}
class Parent extends GrandParent{
	void handed_prop() {
		System.out.println("This "+land_in_acres+" acres of land is inherited from my father(Grandfather)");
	}
}
class Child1 extends Parent{
	void handed_prop() {
		System.out.println("This "+land_in_acres+" acres of land is now mine, which is inherited from my grandfather.");
	}
}
public class Multilevel_inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		GrandParent g=new GrandParent();
		Parent p=new Parent();
		Child1 c=new Child1();
		g.Property();
		p.handed_prop();
		c.handed_prop();

	}

}
