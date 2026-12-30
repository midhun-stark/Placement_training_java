package placement_training_oops;
class Animal2{
	void eat() {
		System.out.println("Animals eat to survive!");
	}
}
class Cat1 extends Animal{
	void eat() {
		System.out.println("Cat also eats to survive");
	}
}
class Kitten1 extends Cat{
	void eat() {
		System.out.println("Kitten also eats to survive");
	}
}
class Puppy1 extends Kitten{
	void eat()
	{
		System.out.println("Puppy also eats to survive");
	}
}

public class Hybrid_inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal2 a=new Animal2();
		Cat1 c=new Cat1();
		Kitten1 k=new Kitten1();
		a.eat();
		c.eat();
		k.eat();
		

	}

}
