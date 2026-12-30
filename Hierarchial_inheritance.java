package placement_training_oops;
class Animal1{
	void eat() {
		System.out.println("Animals eat!");
	}
}
class Cat extends Animal1{
	void eat() {
		System.out.println("Tom the cat likes to eat jerry the mouse.");
		
	}
	void meow() {
		System.out.println("Cat makes meow sounds to communicate.");
	}
}
class Kitten extends Cat{
	void meow() {
		System.out.println("Kitten also makes meow sounds, but in a cute pitch");
	}
}
public class Hierarchial_inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal1 a=new Animal1();
		Cat c=new Cat();
		Kitten k=new Kitten();
		a.eat();
		c.eat();
		c.meow();
		k.meow();

	}

}
