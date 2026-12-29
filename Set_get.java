package placement_training_oops;
class Candidate{
	private int age;
	private String name;
	public void setAge(int age) {
		this.age=age;
	}
	public void setName(String name) {
		this.name=name;
	}
	public int getAge() {
		return age;
	}
	public String getName() {
		return name;
	}
}
public class Set_get {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Candidate c=new Candidate();
		c.setAge(20);
		c.setName("Midhun");
		System.out.println(c.getAge());
		System.out.println(c.getName());

	}

}
