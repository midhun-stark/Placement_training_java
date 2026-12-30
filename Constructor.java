package placement_training_oops;
class Student{
	int id;
	String name;
	Student(){
		id=133;
		name="Midhun";
	}
	void display() {
		System.out.println(id);
		System.out.println(name);
	}
}
public class Constructor {
	public static void main(String[] args) {
		Student s1=new Student();
		s1.display();
	}

}
