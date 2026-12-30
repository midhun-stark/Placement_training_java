package placement_training_oops;
class Mobile{
	private String brand;
	private String model;
	private double price;
	public void setBrand(String brand) {
		this.brand=brand;
	}
	public void setModel(String model) {
		this.model=model;
	}
	public void setPrice(double price) {
		this.price=price;
	}
	String getBrand() {
		return brand;
	}
	String getModel() {
		return model;
	}
	double getPrice() {
		return price;
	}
}

public class Mobile_encap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mobile m1=new Mobile();
		m1.setBrand("Redmi");
		m1.setModel("Turbo 5");
		m1.setPrice(42000.00);
		System.out.println(m1.getBrand());
		System.out.println(m1.getModel());
		System.out.println(m1.getPrice());
		

	}

}
