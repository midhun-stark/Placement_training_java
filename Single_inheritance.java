package placement_training_oops;
class Animal{
	void eat() {
		System.out.println("An animal eats to survive!");
	}
}
class Dog extends Animal{
	void bark() {
		System.out.println("Dog barks to communicate.");
	}
}
class Puppy extends Dog{
	void weep() {
		System.out.println("Puppies make weeping sounds until they grow up.");
	}
}

public class Single_inheritance {

	public static void main(String[] args) {
		/* Inheritance is a oops concept in java one class acquires the properties and behaviour of another class
		 * Advantages: 
		 * Single inheritance, multiple inheritance(not supported until interfaces are used), multilevel inheritance, hybrid inheritance*/
        Animal a =new Animal();
        a.eat();
        Dog d=new Dog();
        d.bark();
	}

}
