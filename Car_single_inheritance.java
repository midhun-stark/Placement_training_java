package placement_training_oops;
class Vehicle{
	void Usage() {
		System.out.println("A vehicle is used to travel from one place to another.");
	}
	void Engine() {
		System.out.println("Engine is the heart of the vehicle, which makes the vehicle to run.");
	}
	void Wheels() {
		System.out.println("The engine powers the wheels to move the vehicle either forward and backward.");
	}
	void Gearbox() {
		System.out.println("The gearbox, which is an another important part of the vehicle, connected to the engine, makes the car go faster.");
	}
	void Brakes() {
		System.out.println("The brakes helps the vehicle to control, reduce the speed and bring the car to a stop.");
	}
}
class Car1 extends Vehicle{
	void Usage() {
		System.out.println("Car is used by people to move from one place to another.");
	}
	void Engine() {
		System.out.println("Cars usually contain 3-4 cylinder engine, powering up the vehicle to go faster");
	}
	void Wheels() {
		System.out.println("The car usually contains 4 wheels");
	}
	void Gearbox() {
		System.out.println("The car has a minimum of 5 gears.");
	}
	void Brakes() {
		System.out.println("The car has a minimum of 2 frontwheel disc brakes.");
	}
}

public class Car_single_inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vehicle v=new Vehicle();
		Car1 c=new Car1();
		v.Usage();
		v.Engine();
		v.Wheels();
		v.Gearbox();
		v.Brakes();
		c.Usage();
		c.Engine();
		c.Wheels();
		c.Gearbox();
		c.Brakes();

	}

}
