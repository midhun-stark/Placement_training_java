package placement_training_oops;
class Students{
	int id;
	String name;
	Students(int i, String n){
		id=i;
		name=n;
	}
	void display() {
		System.out.println(id);
		System.out.println(name);
	}
}
public class Parameterized_cons {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Students s1=new Students(133,"Midhun");
		s1.display();
		

	}

}
