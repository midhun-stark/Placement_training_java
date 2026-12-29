package placement_training_oops;
class Clg{
	private int roll_no;
	private String name;
	void setData(int r, String n) {
		roll_no=r;
		name=n;
	}
	void display() {
		System.out.println("Rollno: "+roll_no);
		System.out.println("Name: "+name);
	}
}
public class Set_data {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Clg s1=new Clg();
		s1.setData(133, "Midhun");
		s1.display();

	}

}
