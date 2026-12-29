package placement_training_oops;

public class Car {
	public static void main(String[]args) {
		
			Main c1=new Main();
			c1.accerlerate();
			c1.accerlerate();
			c1.brake();
			c1.display();
		}
	}

class Main{
	String color="Vivid red";
	int speed=0;
	void accerlerate() {
		speed+=20;
	}
	void brake() {
		speed=0;
	}
	void display() {
		System.out.println("Color :"+color);
		System.out.println("Speed: "+speed);
	}
}

