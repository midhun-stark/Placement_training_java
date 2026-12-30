package placement_training_oops;
class Person1{
	String name;
	int age;
	Person1(String name, int age){
		this.name=name;
		this.age=age;
	}
}
class Student2 extends Person1{
	int roll_no;
	Student2(String name, int age, int roll_no){
		super(name, age);
		this.roll_no=roll_no;
	}
	void display()
	{
		System.out.println(name);
		System.out.println(age);
		System.out.println(roll_no);
		
	}
}



public class Person_student_single_inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub  
		Person1 p=new Person1("Midhun",20);    
		Student2 s=new Student2("Midhun",20,133);    
		s.display();
		

	}

}
